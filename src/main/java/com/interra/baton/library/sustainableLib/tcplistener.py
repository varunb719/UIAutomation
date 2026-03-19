"""
This program works like a TCP server waiting for incoming messages from BATON.

BATON will send alerts whenever specific things happen.

This program will just display those messages on the STDOUT.

"""

import sys
import re

from twisted.internet.protocol import Protocol, Factory
from twisted.internet import reactor

BATON_PORT = 1729


"""
How to register this listener
- If BATON is running on the same machine as this listener, then register
with BATON at IP address: localhost, port: BATON_PORT (1729) above
"""
DumpPath = ''
class BATONListener(Protocol):
    """
    A TCP based server which keeps listening for messages from BATON
    """

    def dataReceived(self, data):
        """
        This function is called whenever data is received on the connection
        """
        """
        Lets print the data on STDOUT
        """
        print(data)
        matchObj = re.match( r'(.*)AutomatedBatonSuite(.*)', BATONListener.DumpPath, re.M|re.I)
        if matchObj:
            Drive = matchObj.group(1)
            LocalBatonDump = Drive + "AutomatedBatonSuite/target/classes/batonDump/"
        LogFile = LocalBatonDump + "TCP.txt"
        FileObj = open(LogFile, "a+", encoding="utf-8", errors="replace")
        FileObj.write(data.decode("utf-8", errors="replace"))
        # FileObj = open(LogFile, "a+")
        # FileObj.write(data.decode("utf-8"))
        FileObj.write("\n")
        FileObj.close()

        LogFile2 = LocalBatonDump + "TCP All Alerts.txt"
        # FileObj2 = open(LogFile2, "a+")
        # FileObj2.write(data.decode("utf-8"))
        FileObj2 = open(LogFile2, "a+", encoding="utf-8", errors="replace")
        FileObj2.write(data.decode("utf-8", errors="replace"))
        FileObj2.write("\n")
        FileObj2.close()
        " Lets now lose connection "
        self.transport.loseConnection()

    def connectionLost(self, reason):
        """
        This function is called when a connection is lost
        """


def main():
    factory = Factory()
    factory.protocol = BATONListener
    port = BATON_PORT
    BATONListener.DumpPath = sys.argv[0]
    if len(sys.argv) > 1:
        try:
            port = int(sys.argv[1])
        except: pass
    print('listening on port: %d for TCP alerts' % port)
    
    reactor.listenTCP(port, factory)

    reactor.run()


if __name__ =='__main__':
    main()

