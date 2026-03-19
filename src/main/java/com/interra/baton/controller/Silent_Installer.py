import os
import re
import time
import sys
import time
import thread
import xmlrpclib
import shutil
import sys
import subprocess
import signal

def RunCommand(Command):
    os.popen(Command).read()
# Automatic Login For Lab Machine #
MachineInfoTable = {
                     r'\\192.168.4.47\BatonQA' : {'username' :'media','password' : 'xp2#$kal1' },                     
                   }
for IP in MachineInfoTable.keys():
    cmd = "net use "+IP+" /user:"+"\""+MachineInfoTable[IP]['username']+"\" "+"\""+MachineInfoTable[IP]['password']+"\""
    thread.start_new_thread(RunCommand,(cmd,))


# -------------------------------------------- #
# This API will write a string to report file  #
# -------------------------------------------- #
global LogFile
QuadPath = sys.argv[0]
matchObj = re.match(r'(.*)AutomatedBatonSuite(.*)',QuadPath,re.M)
LogFolder = matchObj.group(1) +r"AutomatedBatonSuite/src/com/interra/baton_automation/doc/BackWardRunInfo"   
if(not os.path.isdir(LogFolder)):
    os.mkdir(LogFolder)  
Time = time.strftime("_%H.%M.%S", time.localtime())
LogFile = LogFolder+ "/Backward_" + Time + ".txt"      
def WriteToFile(string):
    FileObj = open(LogFile, "a")
    FileObj.write(string)
    FileObj.close()

##Value = "Baton 5.4"
Value = sys.argv[1]+ " "+ sys.argv[2]
print "Baton Edition  :: "+Value+"\n"
WriteToFile("Baton Edition  :: "+Value+"\n")
QuadPath = sys.argv[0]
##matchObj = re.match(r'(.*)AutomatedBatonSuite(.*)',QuadPath,re.M)
##QuadPath = matchObj.group(1)
##print QuadPath
##InstallationFile = os.path.join(QuadPath + "AutomatedBatonSuite/Doc","Installation.txt")
##outputfile = open(InstallationFile, "w")
##outputfile.write(Value)
##outputfile.close() 
if(sys.platform == 'darwin'):
    Baton = xmlrpclib.Server(r'http://admin:admin@localhost:2020/Baton')
else:
    Baton = xmlrpclib.Server(r'http://admin:admin@localhost:8080/Baton')

if(sys.platform != 'darwin'):
    NewPath = os.path.join(r'\\192.168.4.47\BackwardCompatibility',Value)
    Folder = os.listdir(NewPath)
    Final_baton_path = r'\\192.168.4.47\BackwardCompatibility\Final_Baton'
else:
    NewPath = os.path.join(r'/Volumes/DataDrive/BackwardCompatibility',Value)
    Folder = os.listdir(NewPath)
    Final_baton_path = r'/Volumes/DataDrive/BackwardCompatibility/Final_Baton'


PreReq_Path = 'NONE'
WriteToFile("Final_baton_path  :: "+Final_baton_path+"\n")
Installer_List = os.listdir(Final_baton_path)
if(Installer_List != []): 
    for elem in Installer_List:             
        if(re.match(r'(.*)Baton_Enterprise(.*)32(.*)',elem,re.I)):            
            Path = os.path.join(NewPath,'Win 32')            
        if(re.match(r'(.*)Baton_Enterprise(.*)64(.*)',elem,re.I)):
            Path = os.path.join(NewPath,'Win 64') 
        else:            
            if(re.match(r'(.*)Standard(.*)64(.*)',elem,re.I)):
                Path = os.path.join(NewPath,"Win Std",'Win 64')
            elif(re.match(r'(.*)Standard(.*)32(.*)',elem,re.I)):
                Path = os.path.join(NewPath,"Win Std",'Win 32')           
    Build_Arr = os.listdir(Path)
    for value in Build_Arr:
        if(re.match(r'(.*)Baton_Enterprise(.*)',value,re.I)):
            Build_Path = os.path.join(Path,value)
        elif(re.match(r'(.*)Baton_Standard(.*)',value,re.I)):
            Build_Path = os.path.join(Path,value)
        elif(re.match(r'(.*)PreRequisites(.*)',value,re.I)):
            PreReq_Path = os.path.join(Path,value)            
        else:
            Data_Path = os.path.join(Path,value)
            
WriteToFile( "Build_Path : "+Build_Path+"\n")
WriteToFile( "PreReq_Path : "+PreReq_Path+"\n")
WriteToFile( "Data_Path : "+Data_Path+"\n")  


def runCmd(cmd,Build_Path, timeout=None):
    '''
    Will execute a command, read the output and return it back.

    @param cmd: command to execute
    @param timeout: process timeout in seconds
    @return: a tuple of three: first stdout, then stderr, then exit code
    @raise OSError: on missing command or if a timeout was reached
    '''
    ph_out = None # process output
    ph_err = None # stderr
    ph_ret = None # return code

    p = subprocess.Popen(cmd, shell=True,
                         stdout=subprocess.PIPE,
                         stderr=subprocess.PIPE)
    # if timeout is not set wait for process to complete
    if not timeout:
        ph_ret = p.wait()
        print "Please Wait...Installation is running..."
    else:
        count = 0
        while p.poll() is None or timeout > count:
            print "Please Wait...Installation is running..for <"+repr(Build_Path)+">."
            count += 60
            time.sleep(60)
        # if timeout reached, raise an exception
        if count == timeout:
            # starting 2.6 subprocess has a kill() method which is preferable            
            os.kill(p.pid, signal.SIGBREAK)
            raise OSError("Process timeout has been reached")
        ph_ret = p.returncode
    ph_out, ph_err = p.communicate()
    return (ph_out, ph_err, ph_ret)


def UploadLicense():
    QuadPath = sys.argv[0]
    matchObj = re.match(r'(.*)AutomatedBatonSuite(.*)',QuadPath,re.M)
    QuadPath = matchObj.group(1)
    licensefile = QuadPath +r"AutomatedBatonSuite/src/com/interra/baton_automation/doc/interrad.lic"
    license_ = open(licensefile).read()
    LicUpload = Baton.uploadVMLicense(license_)


def Fresh_Installation(Build_Path,PreReq = 'NONE'):   
    if(PreReq != 'NONE'):               
        Path = "msiexec /i " +'"'+PreReq+'"' +" /qn"
        try:
            os.system(Path)
        except:
            print "Problem Occur: During Upgrade Installation..."  
    print "Please wait... Installation process is running..."
    if(sys.platform == 'darwin'):
        path = "sudo installer -pkg " +'"'+Build_Path+'"' +" -target /"
    else:
        path = "msiexec /i " +'"'+Build_Path+'"' +" ADDLOCAL=BatonCheckerServerFeature,BatonVerificationManagerFeature,BatonDBServerFeature /qn"
    try:
        os.system(path)
    except:
        print "Problem Occur: During Fresh Installation..."    
    print "Installation is Completed Successfully"
    # Upload license file #
    UploadLicense()
    Replace_database(Data_Path)
 
        
def Replace_database(Data_Path):   
    StopVMandCSServices() 
    if(sys.platform == 'win32'):     
        try:
            shutil.copy2(Data_Path,ur'C:\batonSites\VerificationManager\var')
            shutil.copy2(Data_Path,ur'C:\batonSites\DBServer\var')
            print "Database is replaced successfully"
        except:
            print "Database is not replaced some problem occur during copy"
    else:
        try:
            shutil.copy2(Data_Path,os.path.join(r'/Applications/Baton'+'batonSites','VerificationManager','var'))            
            print "Database is replaced successfully"
        except:
            print "Database is not replaced some problem occur during copy"       
    StartVMandCSServices()
    time.sleep(20)                                 


def StopVMandCSServices():    
    #Restart Checker services#          
    if (sys.platform == 'darwin'):
        MatchObj = re.match(r'(.*)batonSites(.*)',CmndLinePath,re.I)
        StopCS = os.path.join(r'/Applications/Baton','batonSites','CheckerServer','bin','zopectl ')
        os.system(StopCS+'stop')
    else:
        # Stop Local Checker Service
        PIDFILE = os.path.join (r"C:\batonSites\CheckerServer", "log", "nginx", "nginx.pid")
        PID = None
        try:
            PID = file (PIDFILE).read ().strip ()
        except IOError:
            pass

        if PID:    
            os.system ("taskkill /F /T /PID %s" % (PID))    
        StopCS = os.path.join('net '+'stop '+'"Baton Checker Server"')
        os.system(StopCS)                
    #stop VM services#          
    if (sys.platform == 'darwin'):
        MatchObj = re.match(r'(.*)batonSites(.*)',CmndLinePath,re.I)
        StopCS = os.path.join(r'/Applications/Baton','batonSites','VerificationManager','bin','zopectl ')
        os.system(StopCS+'stop')
    else:
        # Stop Local Checker Service
        PIDFILE = os.path.join (r"C:\batonSites\VerificationManager", "log", "nginx", "nginx.pid")
        PID = None
        try:
            PID = file (PIDFILE).read ().strip ()
        except IOError:
            pass

        if PID:    
            os.system ("taskkill /F /T /PID %s" % (PID))
        StopVM = os.path.join('net '+'stop '+'"Baton Verification Manager"')
        os.system(StopVM)
    #stop DB services#          
    if (sys.platform == 'darwin'):            
        StopCS = os.path.join(r'/Applications/Baton','batonSites','DBServer','bin','zopectl ')
        os.system(StopCS+'stop')
    else:
        StopCS = os.path.join('net '+'stop '+'"Baton Zeo Server"')
        os.system(StopCS)
    
def StartVMandCSServices():
    #stop DB services#          
    if (sys.platform == 'darwin'):        
        StartDB = os.path.join(r'/Applications/Baton','batonSites','DBServer','bin','zopectl ')
        os.system(StartDB+'start')
    else:
        StartDB = os.path.join('net '+'start '+'"Baton Zeo Server"')
        os.system(StartDB) 
    #start Checker and VM services#          
    if (sys.platform == 'darwin'):        
        StartCS = os.path.join(r'/Applications/Baton','batonSites','CheckerServer','bin','zopectl ')
        os.system(StartCS+'start')
    else:
        StartCS = os.path.join('net '+'start '+'"Baton Checker Server"')
        os.system(StartCS)    
    #Restart Checker and VM services#          
    if (sys.platform == 'darwin'):        
        StartVM = os.path.join(r'/Applications/Baton','batonSites','VerificationManager','bin','zopectl ')
        os.system(StartVM+'start')
    else:
        StartVM = os.path.join('net '+'start '+'"Baton Verification Manager"')
        os.system(StartVM) 
            
###Baton_PreRequisites_v5.0M2_Win64
def Upgarde_Installation(Installer_List):
    print "Please wait... Upgrade process is running..."
    StopVMandCSServices()
    print len(Installer_List)
    if(len(Installer_List) == 2):
        PreReq_Path = os.path.join(Final_baton_path,Installer_List[1])
        print PreReq_Path                   
        Path = "msiexec /i " +'"'+PreReq_Path+'"' +" /qn"
        try:
            os.system(Path)
        except:
            print "Problem Occur: During Upgrade Installation..."         
    Upgrade_Path = os.path.join(Final_baton_path,Installer_List[0])   
    if(sys.platform == 'darwin'):
        Path = "sudo installer -pkg " +'"'+Upgrade_Path+'"' +" -target /"
    else:
        print Path
        Up_Path = "msiexec /i " +'"'+Upgrade_Path+'"' +" ADDLOCAL=BatonCheckerServerFeature,BatonVerificationManagerFeature,BatonDBServerFeature /qn"
    try:
        os.system(Up_Path)
    except:
        print "Problem Occur: During Upgrade Installation..."   
    print "Upgradation process is completed"
    StartVMandCSServices()
    time.sleep(20)
    
def UnInstallation(Installer_List):
    StopVMandCSServices()
    if(sys.platform == 'darwin'):
        if(not os.path.isdir(r'/Applications/Baton')):
            print "Baton does not exist.." 
            return
    else:
        if(not os.path.isdir(ur'C:\batonSites')):
            print "Baton does not exist.." 
            return
    if(len(Installer_List) == 2):
        Uninstaller_Path = os.path.join(Final_baton_path,Installer_List[1])   
        Path = "msiexec /x " +'"'+Uninstaller_Path+'"' +" /qn"
        try:
            os.system(Path)
        except:
            print "Problem Occur: During Upgrade Installation..."   
    Uninstaller_Path = os.path.join(Final_baton_path,Installer_List[0])  
    if(sys.platform == 'darwin'):
        try:        
            if(os.path.isdir(r'/Applications/Baton')):
                try:
                    shutil.rmtree(ur'/Applications/Baton')
                    print "UnInstallation is Completed Successfully"
                except Exception,e:
                    print e
                    pass
            else:
                print "Baton is not exists.."  
        except:
            print "Baton is not installed for un installation process..."
            pass
        
    else: 
        Path = "msiexec /x " +'"'+Uninstaller_Path+'"' +" ADDLOCAL=BatonCheckerServerFeature,BatonVerificationManagerFeature,BatonDBServerFeature /qn"
    try:
        os.system(Path)
    except:
        print "Problem Occur: During Upgrade Installation..."   
    try:        
        if(os.path.isdir(ur'C:\batonSites')):
            try:
                shutil.rmtree(ur'C:\batonSites')
                print "UnInstallation is Completed Successfully"
            except Exception,e:
                print e
                pass
        else:
            print "Baton does not exist.."  
    except:
        print "Baton is not installed for un installation process..."
        pass
        


                
WriteToFile( "Uninstallation process is being started....."+"\n" ) 
UnInstallation(Installer_List)
time.sleep(30)        
WriteToFile( "Fresh Installation process is being started....."+"\n" )
Fresh_Installation(Build_Path,PreReq_Path)
time.sleep(30) 
WriteToFile( "Upgarde Installation process is being started....."+"\n" ) 
Upgarde_Installation(Installer_List)
time.sleep(20)
Baton = GetBatonObject()
while not Baton.installationIsComplete():
    time.sleep(10)
    print "Upgrading"    
print "End time :: "+str(datetime.now())+"\n"
WriteToFile( "End time :: "+str(datetime.now())+"\n" )
time.sleep(60)

