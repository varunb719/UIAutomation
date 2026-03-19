"""
This program works like a UDP server waiting for incoming messages from BATON.

BATON will send alerts whenever specific things happen.

This program will just display those messages on the STDOUT.
"""

import sys
import re

from twisted.internet.protocol import DatagramProtocol
from twisted.internet import reactor


BATON_PORT = 1234

"""
How to register this listener
- If BATON is running on the same machine as this listener, then register
with BATON at IP address: localhost, port: BATON_PORT (1729) above
"""
DumpPath = ''

class BATONListener(DatagramProtocol):

    def datagramReceived(self, data, ip_port):
        host, port = ip_port[0], ip_port[1]
        print("Received from %s:%d" % (host, port))
        print(data)
        matchObj = re.match( r'(.*)AutomatedBatonSuite(.*)', BATONListener.DumpPath, re.M|re.I)
        if matchObj:            
            Drive = matchObj.group(1)
            LocalBatonDump = Drive + "AutomatedBatonSuite/target/classes/batonDump/"
        LogFile = LocalBatonDump + "UDP.txt"
        FileObj = open(LogFile, "a+", encoding="utf-8", errors="replace")
        FileObj.write(data.decode("utf-8", errors="replace"))
        FileObj.write("\n")
        FileObj.close()

        LogFile2 = LocalBatonDump + "UDP All Alerts.txt"
        FileObj2 = open(LogFile2, "a+", encoding="utf-8", errors="replace")
        FileObj2.write(data.decode("utf-8", errors="replace"))
        FileObj2.write("\n")
        FileObj2.close()


def main():
    port = BATON_PORT
    BATONListener.DumpPath = sys.argv[0]
    if len(sys.argv) > 1:
        try:
            port = int(sys.argv[1])
        except:
            pass
    print('listening on port: %d for UDP alerts' % port)
    reactor.listenUDP(port, BATONListener())
    reactor.run()


if __name__ == '__main__':
    main()
