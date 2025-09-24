Built Banking Project using separe microservices so we have run in the below order

--Start Docker (where it has Kafka, Redis)
--We can have Docker for all the applications (MySQL,Intellij,Kafka,Redis,PostMan(for http testing),Docker App for strating containers)
--If we dont have docker we need to start Mysql and update the connection reference and correct dependencies and credentials in all Microservices
--Start Eureka Server
--Start the Microservices
--API_Gateway is in place the Hostaddress will be same for all
