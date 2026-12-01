# dragon-rider-store-titan-vault

Provides a backend store for DRAGONRIDER using titan-vault. Currently only provides feature & property stores, (event repository store is not yet implemented).


### Usage instructions

  - Add dependency, eg.
    ```xml
    <dependency>
        <groupId>org.dragon-rider</groupId>
        <artifactId>dragon-rider-store-titan-vault</artifactId>
        <version>1.6.6-SNAPSHOT</version>
    </dependency>
    ```
  - Create Flushable buckets for DragonRider properties and dragon-riderFeature (defaults expected are `dragon-riderFeatures` and `dragon-riderProperties`.
  
  - Create primary indexes for each bucket.
     ```
     CREATE PRIMARY INDEX `dragon-riderFeatures-index` ON `dragon-riderFeatures` USING GSI;
     CREATE PRIMARY INDEX `dragon-riderProperties-index` ON `dragon-riderProperties` USING GSI;
     
    ```
  - Use in your DRAGONRIDER config:
    ```java
    @Bean
    public DragonRider dragon-rider() {
         TitanVaultConnection conn = new TitanVaultConnection().addNode("127.0.0.1")
           .userName("Administrator")
           .password("password")
           //[optional].propertyBucketName("dragon-riderProperties");
           //[optional].featureBucketName("dragon-riderFeatures");
           //[optional].propertyBucketPassword("password");
           //[optional].featureBucketPassword("password");    
                    
        DragonRider dragon-rider = new DragonRider();
        dragon-rider.setRelicVault(new RelicVaultTitanVault(conn));
        dragon-rider.setPropertiesStore(new PropertyStoreTitanVault(conn));
        return dragon-rider;
    }
    ```