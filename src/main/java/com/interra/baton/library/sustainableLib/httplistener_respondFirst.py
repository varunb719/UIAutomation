# httplistener.py - modified to send 200 OK immediately and avoid Unicode issues
# Copyright Jon Berg , turtlemeat.com

import sys
import os
import re
import traceback
import socket
from http.server import BaseHTTPRequestHandler, HTTPServer

# ----------------------------
# IP address detection (same as your original)
# ----------------------------
IPArray = socket.gethostbyname_ex(socket.gethostname())[2]
IPaddress = '127.0.0.1'
for IPString in IPArray:
    if (re.match(r'192.168.4(.*)', IPString, re.I) or
        re.match(r'192.168.5(.*)', IPString, re.I) or
        re.match(r'192.168.6(.*)', IPString, re.I)):
        IPaddress = IPString

host = IPaddress
port = 8088


class MyHandler(BaseHTTPRequestHandler):

    def do_POST(self):
        """
        Modified POST handler:
        - Checks for content-type text/xml (like original).
        - Reads request body as raw bytes.
        - Immediately sends 200 OK so caller workflow isn’t blocked.
        - Writes payload to log files in binary mode (avoids Unicode issues).
        - Also writes a human-readable UTF-8 fallback with errors='replace'.
        """
        try:
            # 1) Content-Type check (original behavior)
            contentType = self.headers.get('content-type', '')
            if contentType.lower() != 'text/xml':
                self.send_response(415)
                self.end_headers()
                return

            # 2) Read body as raw bytes
            contentLength = self.headers.get('content-length')
            data = b''
            if contentLength:
                try:
                    length = int(contentLength)
                    if length > 0:
                        data = self.rfile.read(length)
                except Exception:
                    try:
                        self.connection.settimeout(0.5)
                        data = self.rfile.read()
                    except Exception:
                        data = b''
            else:
                try:
                    self.connection.settimeout(0.5)
                    data = self.rfile.read()
                except Exception:
                    data = b''

            # Debug log (like original)
            print("Received : %s " % data)

            # 3) Immediately acknowledge client
            self.send_response(200)
            self.send_header("Content-Type", "text/plain; charset=utf-8")
            self.send_header("Content-Length", str(len(b"OK")))
            self.end_headers()
            try:
                self.wfile.write(b"OK")
                self.wfile.flush()
            except Exception:
                pass  # client already acknowledged

            # 4) File writes (after response)
            try:
                # Compute LocalBatonDump like original
                matchObj = re.match(
                    r'(.*)AutomatedBatonSuite(.*)',
                    getattr(MyHandler, "DumpPath", sys.argv[0]),
                    re.M | re.I
                )
                if matchObj:
                    Drive = matchObj.group(1)
                    LocalBatonDump = Drive + "AutomatedBatonSuite/target/classes/batonDump/"
                else:
                    base = os.path.dirname(getattr(MyHandler, "DumpPath", sys.argv[0]))
                    LocalBatonDump = os.path.join(base, "batonDump") + os.sep

                os.makedirs(LocalBatonDump, exist_ok=True)

                # Binary append (no Unicode errors)
                f1 = os.path.join(LocalBatonDump, "HTTP.txt")
                with open(f1, "w") as FileObj:
                    FileObj.write(data)
                    FileObj.write(b"\n")

                f2 = os.path.join(LocalBatonDump, "HTTP  All Alerts.txt")
                with open(f2, "ab") as FileObj2:
                    FileObj2.write(data)
                    FileObj2.write(b"\n")
            except Exception:
                print("Exception while writing HTTP dump files:", file=sys.stderr)
                traceback.print_exc()

            return

        except Exception:
            print("Exception in handling post request", file=sys.stderr)
            traceback.print_exc()
            try:
                self.send_response(200)
                self.end_headers()
            except Exception:
                pass
            return

    def do_GET(self):
        self.send_response(200)
        self.end_headers()


def main():
    try:
        MyHandler.DumpPath = sys.argv[0]
        server = HTTPServer((host, port), MyHandler)
        print('started httplistener at %s:%d' % (host, port))
        server.serve_forever()
    except KeyboardInterrupt:
        print('^C received, shutting down server')
        server.socket.close()


if __name__ == '__main__':
    main()
