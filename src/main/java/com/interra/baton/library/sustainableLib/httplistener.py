# Copyright Jon Berg , turtlemeat.com

import string, time
from os import curdir, sep
from http.server import BaseHTTPRequestHandler, HTTPServer
import socket
import sys
import re

IPArray = socket.gethostbyname_ex(socket.gethostname())[2]
for IPString in IPArray:
    if(re.match(r'192.168.4(.*)',IPString,re.I) or re.match(r'192.168.5(.*)',IPString,re.I)or re.match(r'192.168.6(.*)',IPString,re.I)):
        IPaddress = IPString


host = IPaddress
port = 8088


class MyHandler(BaseHTTPRequestHandler):

    def do_POST(self):
        # Always send 200, even if anything fails during handling
        try:
            contentType = self.headers.get('content-type', '')
            # (No 415; we will still accept and respond 200 per requirement)

            contentLength = self.headers.get('content-length')
            try:
                contentLength = int(contentLength) if contentLength else 0
            except:
                contentLength = 0

            data = self.rfile.read(contentLength) if contentLength > 0 else b""
            print("Received : %s " % data)

            matchObj = re.match( r'(.*)AutomatedBatonSuite(.*)', MyHandler.DumpPath, re.M|re.I)
            if matchObj:
                Drive = matchObj.group(1)
                LocalBatonDump = Drive + "AutomatedBatonSuite/target/classes/batonDump/"
            else:
                # If this doesn't match in your runtime, writes may fail; we still return 200.
                # (No other behavior changed as requested)
                LocalBatonDump = "batonDump/"

            # HTTP.txt => fresh file
            LogFile = LocalBatonDump + "HTTP.txt"
            FileObj = open(LogFile, "w", encoding="utf-8", errors="replace")
            FileObj.write(data.decode("utf-8", errors="replace"))
            print("Writing in HTTP file done successfully")
            FileObj.write("\n")
            FileObj.close()

            # HTTP  All Alerts.txt => append
            LogFile2 = LocalBatonDump + "HTTP  All Alerts.txt"
            FileObj2 = open(LogFile2, "a+", encoding="utf-8", errors="replace")
            FileObj2.write(data.decode("utf-8", errors="replace"))
            FileObj2.write("\n")
            FileObj2.close()
            print("Writing in HTTPAll Alerts file done successfully")

        except Exception as e:
            # Keep behavior simple: log, but do not change response code
            print("Exception in handling post request: %s" % e)

        finally:
            # Always return 200 so the Java side marks it complete
            try:
                self.send_response(200)
                self.end_headers()
            except Exception as e:
                print("Exception sending response: %s" % e)

    def do_GET(self):
        self.send_response(200, message=None)
        # https://stackoverflow.com/questions/48105448/python-http-server-client-remote-end-closed-connection-without-response-error
        # Otherwise this raises RemoteDisconnectedError
        self.end_headers()


def main():
    try:
        MyHandler.DumpPath = sys.argv[0]
        server = HTTPServer((host, port), MyHandler)
        print ('started httplistener at %s:%d' %(host,port))
        server.serve_forever()
    except KeyboardInterrupt:
        print ('^C received, shutting down server')
        server.socket.close()

if __name__ == '__main__':
    main()
