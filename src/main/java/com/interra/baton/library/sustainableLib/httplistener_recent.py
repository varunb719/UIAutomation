# Copyright Jon Berg , turtlemeat.com

import string, cgi, time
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
        try:
            contentType = self.headers.get('content-type', '')
            if contentType.lower() != 'text/xml':
                # we will handle only xml data
                self.send_response(415)
                return
            contentLength = self.headers.get('content-length')
            if not contentLength:
                # no data is supplied
                return
            contentLength = int(contentLength)
            data = self.rfile.read(contentLength)
            print("Received : %s " % data)
            matchObj = re.match( r'(.*)AutomatedBatonSuite(.*)', MyHandler.DumpPath, re.M|re.I)
            if matchObj:
                Drive = matchObj.group(1)
                LocalBatonDump = Drive + "AutomatedBatonSuite/target/classes/batonDump/"
            LogFile = LocalBatonDump + "HTTP.txt"
            FileObj = open(LogFile, "w", encoding="utf-8", errors="replace")
            FileObj.write(data.decode("utf-8", errors="replace"))
            print("Writing in HTTP file done successfully")
            # FileObj = open(LogFile, "w")
            # FileObj.write(data.decode("utf-8"))
            FileObj.write("\n")
            FileObj.close()
            self.send_response(200)
           
            LogFile2 = LocalBatonDump + "HTTP  All Alerts.txt"
            # FileObj2 = open(LogFile2, "a+")
            # FileObj2.write(data.decode("utf-8"))
            FileObj2 = open(LogFile2, "a+", encoding="utf-8", errors="replace")
            FileObj2.write(data.decode("utf-8", errors="replace"))
            FileObj2.write("\n")
            FileObj2.close()
            print("Writing in HTTPAll Alerts file done successfully")
            self.send_response(200)
            self.end_headers()
        except:
            self.send_response(200)
            self.end_headers()
            print("Exception in handling post request")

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
