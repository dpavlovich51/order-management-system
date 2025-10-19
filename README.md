
 - docker compose 

 - - - 
### Kafka
#### Warn 
We do not use any security protocols for communication with kafka like TLS (SSL). All data is plain text without any encryption.

### Setup Environment
You have a folder named 'scripts' that contains all the necessary scripts to set up the environment.

- Create folders for Kafka data
``` bash
sh ./scripts/setup_kafka_folders.sh
```
- Run container via docker compose
``` bash
docker compose up -d
```
#### Setup tunnel to have public url
Open public url: https://oms-76d8fc6a.loca.lt/
- Run
``` bash
npx localtunnel --subdomain oms-76d8fc6a --port 8080
```
- Get password
``` bash
wget -q -O - https://loca.lt/mytunnelpassword
```
- Visit https://oms-76d8fc6a.loca.lt/
- Paste password your password
- - -
#### Stop and clean environment
 - Stop environment and remove containers 
``` bash
docker compose down
```
 - Remove mounted folders  
``` bash
sh ./scripts/remove_kafka_folders.sh
```