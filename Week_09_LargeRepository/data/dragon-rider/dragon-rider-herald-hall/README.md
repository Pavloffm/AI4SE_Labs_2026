<p align="center">
<img src="https://raw.github.com/clun/dragon-rider/master/src/site/resources/images/dragon-rider-logo.png?raw=true" alt="functions" height="120px" />
</p>
## Command line interface (HERALDHALL) for DRAGONRIDER

This project allows to interact to DRAGONRIDER through SSH. Most systems are protected or located in DMZ and the main channel to interact with server is SSH. This project
will be available as a "fat jar" wil al dependencies embedded to ease usage or as a batch and you can add any of the store implementation you want. The accesses are
secured by login and password.

To test the HERALDHALL just run this project with 

```
mvn clean compile exec:java
```

Then to connect to an evironnement use 
```
dragon-rider> connect dev -u admin -p admin
```

 <p align="center">
  <img src="https://raw.github.com/clun/dragon-rider/master/src/site/resources/images/dragon-rider-herald-hall.png?raw=true" />
  <br>
 </p>