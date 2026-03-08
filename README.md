<<<<<<< HEAD
### ebike-management
配置、生产信息、运维用户


### 运行参数
```shell
java -jar \
-server \
-Xms2G \
-Xmx2G \
-XX:+UseG1GC \
-XX:+UnlockExperimentalVMOptions \
-XX:MaxGCPauseMillis=200 \
-XX:InitiatingHeapOccupancyPercent=45 \
-XX:G1MixedGCLiveThresholdPercent=65 \
-XX:MaxTenuringThreshold=10 \
-XX:+UseCompressedOops \
-verbose:gc \
-Xloggc:./logs/jvmGcLog.txt \
-XX:+UseGCLogFileRotation \
-XX:NumberOfGCLogFiles=10 \
-XX:GCLogFileSize=20M \
-XX:+PrintGCDetails \
-XX:+PrintGCDateStamps \
-XX:+PrintGCTimeStamps \
-XX:+HeapDumpOnOutOfMemoryError \
-XX:HeapDumpPath=./logs \
-XX:ErrorFile=./logs/java_error.log \
-Dfile.encoding=utf-8 \
-Dproject.log.path=./logs \
-XX:+HeapDumpOnOutOfMemoryError \
ebike-management-start-0.0.1-SNAPSHOT.jar \
--spring.profiles.active=prod > /dev/null 2>&1 &

```
=======
# ebike-management-master

>>>>>>> b7b31691afd45731c8e5cb540cee04aea98c5e93
