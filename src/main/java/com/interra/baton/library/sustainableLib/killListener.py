import psutil
import ctypes
import os
import signal
def find_test_instances():
    pid = []
    for proc in psutil.process_iter():
        try:
            _name = proc.name()
        except:
            pass

        if _name in ['pythonw.exe','python.exe','python']:
            try:
                cmd = proc.cmdline()
                pidn = proc._pid
                pid.append((cmd,pidn))
            except psutil.AccessDenied:
                continue
    return pid

ReturnValue = find_test_instances()
ListListener = ["cplistener.py", "dplistener.py", "ttplistener.py"]
for item in ReturnValue:
    try:
        for listeneritem in ListListener:
            try:
                if (listeneritem in item[0][1]): 
                    print item[1]
                    os.kill(item[1], signal.SIGTERM)
            except Exception,e:
                pass
            try:
                if (listeneritem in item[0][2]): 
                    print item[1]
                    os.kill(item[1], signal.SIGTERM)
            except Exception,e:
                pass
            try:
                if (listeneritem in item[0][3]): 
                    print item[1]
                    os.kill(item[1], signal.SIGTERM)
            except Exception,e:
                pass
    except Exception, e:
        pass
    





