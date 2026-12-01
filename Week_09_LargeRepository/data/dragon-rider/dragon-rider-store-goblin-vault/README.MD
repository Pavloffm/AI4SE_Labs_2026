# GOBLINVAULT STORE

Structure of the DB
```shell
goblin-vault(main):008:0> list
TABLE
dragon-rider_features
dragon-rider_properties
2 row(s) in 0.0100 seconds
=> ["dragon-rider_features", "dragon-rider_properties"]
```

Structure of properties
```sh
goblin-vault(main):021:0> describe 'dragon-rider_properties'
Table dragon-rider_properties is ENABLED
dragon-rider_properties
COLUMN FAMILIES DESCRIPTION
{NAME => 'p', BLOOMFILTER => 'ROW', VERSIONS => '1', IN_MEMORY => 'false', KEEP_DELETED_CELLS => 'FALSE', DATA_BLOCK_ENCO
DING => 'NONE', TTL => 'FOREVER', COMPRESSION => 'NONE', MIN_VERSIONS => '0', BLOCKCACHE => 'true', BLOCKSIZE => '65536',
 REPLICATION_SCOPE => '0'}
1 row(s) in 0.0170 seconds
```

List a rows in properties
```shell
goblin-vault(main):020:0> count 'dragon-rider_properties', INTERVAL => 1
Current count: 1, row: a
Current count: 2, row: addPropertyOKsimple
Current count: 3, row: b
Current count: 4, row: c
Current count: 5, row: d
Current count: 6, row: ddate
Current count: 7, row: e
Current count: 8, row: f
Current count: 9, row: g
Current count: 10, row: log
Current count: 11, row: logX
Current count: 12, row: logi
Current count: 13, row: readOKFixed
Current count: 14, row: toto
Current count: 15, row: updateKOInvalidValue
Current count: 16, row: updateOK
16 row(s) in 0.1600 seconds
```

Structure propoerty
```shell
goblin-vault(main):023:0> get 'dragon-rider_properties', 'a'
COLUMN                          CELL
 p:CLAZZ                        timestamp=1495305004143, value=org.dragon-rider.property.EstateScroll
 p:DESCRIPTION                  timestamp=1495305004143, value=
 p:FIXEDVALUES                  timestamp=1495305004143, value=["AMER","EAST"]
 p:UID                          timestamp=1495305004143, value=a
 p:VALUE                        timestamp=1495305004143, value=AMER
1 row(s) in 0.0470 seconds
```


Structure feature
```shell

goblin-vault(main):002:0> get 'dragon-rider_features', 'first'
COLUMN                    CELL
 f:DESCRIPTION            timestamp=1494798377844, value=description
 f:ENABLE                 timestamp=1494798377844, value=\xFF
 f:GROUPNAME              timestamp=1494798377844, value=
 f:ROLES                  timestamp=1494798377844, value=["USER"]
 f:STRATEGY               timestamp=1494798377844, value=null
 f:UID                    timestamp=1494798377844, value=first
 p:digitValue             timestamp=1494798377844, value={"name":"digitValue","description":null,"t
                          ype":"org.dragon-rider.property.PropertyInt","value":"1","fixedValues":["0","1","
                          2","3"]}
 p:myLogLevel             timestamp=1494798377844, value={"name":"myLogLevel","description":null,"t
                          ype":"org.dragon-rider.property.PropertyLogLevel","value":"DEBUG","fixedValues":[
                          "TRACE","ERROR","INFO","DEBUG","FATAL","WARN"]}
 p:ppListInt              timestamp=1494798377844, value={"name":"ppListInt","description":null,"ty
                          pe":"org.dragon-rider.property.EstateScroll","value":"12,13,14","fixedValues":n
                          ull}
 p:ppboolean              timestamp=1494798377844, value={"name":"ppboolean","description":null,"ty
                          pe":"org.dragon-rider.property.PropertyBoolean","value":"true","fixedValues":["fa
                          lse","true"]}
 p:ppdouble               timestamp=1494798377844, value={"name":"ppdouble","description":null,"typ
                          e":"org.dragon-rider.property.PropertyDouble","value":"12.5","fixedValues":null}
 p:ppint                  timestamp=1494798377844, value={"name":"ppint","description":null,"type":
                          "org.dragon-rider.property.PropertyInt","value":"12","fixedValues":null}
 p:ppstring               timestamp=1494798377844, value={"name":"ppstring","description":null,"typ
                          e":"org.dragon-rider.property.EstateScroll","value":"hello","fixedValues":null}
 p:regionIdentifier       timestamp=1494798377844, value={"name":"regionIdentifier","description":n
                          ull,"type":"org.dragon-rider.property.EstateScroll","value":"AMER","fixedValues
                          ":["SSSS","AMER","EAST"]}
```