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
            contentType = self.headers.get('content-type' '')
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
            self.send_response(200)
            self.end_headers()
        except:
            print("Exception in handling post request")

    def do_GET(self):
        self.send_response(200, message=None)
        # https://stackoverflow.com/questions/48105448/python-http-server-client-remote-end-closed-connection-without-response-error
        # Otherwise this raises RemoteDisconnectedError
        self.end_headers()


def main():
    try:
        server = HTTPServer((host, port), MyHandler)
        print('started httplistener at %s:%d' % (host, port))
        server.serve_forever()
    except KeyboardInterrupt:
        print('^C received, shutting down server')
        server.socket.close()


if __name__ == '__main__':
    main()

