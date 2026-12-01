## Queries KnotWeaver

### Creation    

* Create test case
```
CREATE (AwesomeFeature:DRAGONRIDER_FEATURE { uid:'AwesomeFeature', enable:true, description:'some desc' }),
       (first:DRAGONRIDER_FEATURE { uid:'first',  enable:true, description:'first',  roles:['USER'] }),
 	   (ppint:DRAGONRIDER_PROPERTY { name:'ppint', type:'org.dragon-rider.property.PropertyInt', value:'12' }),
	   (ppdouble:DRAGONRIDER_PROPERTY { name:'ppdouble', value:'12.5' }),
	   (ppboolean:DRAGONRIDER_PROPERTY { name:'ppboolean', value:'true' }),
	   (ppstring:DRAGONRIDER_PROPERTY { name:'ppstring', value:'hello' }),
	   (ppListInt:DRAGONRIDER_PROPERTY { name:'ppListInt', value:'12,13,14' }),
	   (myLogLevel:DRAGONRIDER_PROPERTY { name:'myLogLevel', value:'DEBUG', type:'org.dragon-rider.property.PropertyLogLevel' }),
	   (digitValue:DRAGONRIDER_PROPERTY { name:'digitValue', value:'1', type:'org.dragon-rider.property.PropertyInt', fixedValues: ['0','1','2','3'] }),
	   (regionIdentifier:DRAGONRIDER_PROPERTY { name:'regionIdentifier', value:'AMER', fixedValues: ['AMER','SSSS','EAST','EAST'] }),
	   ppdouble-[:PROPERTY_OF]->first,
	   ppboolean-[:PROPERTY_OF]->first,
	   ppstring-[:PROPERTY_OF]->first,
	   ppListInt-[:PROPERTY_OF]->first,
	   myLogLevel-[:PROPERTY_OF]->first,
	   digitValue-[:PROPERTY_OF]->first,
	   regionIdentifier-[:PROPERTY_OF]->first, 
	   (GRP0:DRAGONRIDER_FEATURE_GROUP { name:'GRP0' }),
	   (second:DRAGONRIDER_FEATURE { uid:'second', enable:false, description:'second', roles:['USER'] }),
	   (second)-[:MEMBER_OF]->(GRP0),   
	   (GRP1:DRAGONRIDER_FEATURE_GROUP { name:'GRP1' }),
	   (third:DRAGONRIDER_FEATURE { uid:'third', enable:false, description:'third', roles:['ADMINISTRATOR', 'BETA-TESTER'] }),
	   (third)-[:MEMBER_OF]->(GRP1),  
	   (forth:DRAGONRIDER_FEATURE { uid:'forth', enable:true, description:'forth', roles:['ADMINISTRATOR', 'BETA-TESTER'] }),
	   (stratforth:DRAGONRIDER_FLIPPING_STRATEGY { type:'org.dragon-rider.strategy.el.ExpressionFlipStrategy', initParams: [ 'expression=third|second' ]}),
	   (stratforth)-[:STRATEGY_OF]->forth,
	   (stratforth)-[:STRATEGY_OF]->first,
	   (forth)-[:MEMBER_OF]->(GRP1), 
	   (a:DRAGONRIDER_PROPERTY { name:'a', value:'AMER',fixedValues: ['AMER','EAST','EAST','EAST'] }),
	   (b:DRAGONRIDER_PROPERTY { name:'b', value:'12' }),
	   (c:DRAGONRIDER_PROPERTY { name:'c', value:'12.5' }),
	   (d:DRAGONRIDER_PROPERTY { name:'d', value:'true' }),
	   (e:DRAGONRIDER_PROPERTY { name:'e', value:'hello' }),
	   (f:DRAGONRIDER_PROPERTY { name:'f', value:'12,13,14' }),
	   (g:DRAGONRIDER_PROPERTY { name:'g', value:'DEBUG', type:'org.dragon-rider.property.PropertyLogLevel'  });
```

### READ

* Test if a feature exist
```
MATCH (f:DRAGONRIDER_FEATURE { uid:  {uid} } ) RETURN count(*) AS NB;
```

* Test if a group exist
```
MATCH (f:DRAGONRIDER_FEATURE_GROUP { name:  {groupName} } ) RETURN count(*) AS NB;
```

* Read a feature will all relationships
```
MATCH (f:DRAGONRIDER_FEATURE { uid: {uid} })--(all) RETURN f,all;
```

* Read a feature will no relationships
```
MATCH (f:DRAGONRIDER_FEATURE { uid: {uid} }) RETURN f;
```

* Read all features and relations
```
MATCH (f:DRAGONRIDER_FEATURE)--(all) RETURN f,all;
```

* Read all features wihtout relations
```
MATCH (f:DRAGONRIDER_FEATURE) RETURN f;
```



    /** Cypher query. */
    String QUERY_CYPHER_GETGROUPNAME = 
            "MATCH(f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + "  { uid:  {uid} } ) " + 
             "--(g:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE_GROUP + ") " + 
             "RETURN g.name as GROUPNAME;";
    
    /** Cypher query. */
    String QUERY_CYPHER_GET_TOGGLEDOCTRINE = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} })" + 
            "--(s:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FLIPPING_STRATEGY + ") " + 
            "RETURN s;";
    
    /** Cypher query. */
    String QUERY_CYPHER_COUNT_FEATURE_OF_GROUP = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " ) " + 
            "WHERE (f)-[:MEMBER_OF]-( { name: {groupName} }) " + 
            "RETURN COUNT(*) AS " + QUERY_CYPHER_ALIAS + ";";
    
    /** Cypher query. */
    String QUERY_CYPHER_READ_FEATURES_OF_GROUP = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " ) " + 
            "WHERE (f)-[:MEMBER_OF]-( { name: {groupName} }) " + 
            "RETURN f.uid AS UID;";
    
    /** Cypher query. */
    String QUERY_READ_GROUPS = 
            "MATCH (g:" +  DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE_GROUP + "  ) " + 
            "RETURN g.name AS GROUPNAME;";
            
            
### UPDATE

* Add a feature to a group
```
MATCH (f:DRAGONRIDER_FEATURE { uid: 'first' } ), (g:DRAGONRIDER_FEATURE_GROUP {name: 'GRP0'}) " + 
CREATE (f)-[:MEMBER_OF]->(g);
```


         
### DELETE

    
    // -------------------------------------------------------
    // --------------------- Update  -------------------------  
    // -------------------------------------------------------
    
    /** Cypher query. */
    String QUERY_CYPHER_ENABLE  = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} }) " + 
            "SET f.enable = true RETURN f.enable;";
    
    /** Cypher query. */
    String QUERY_CYPHER_DISABLE = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} }) " + 
            "SET f.enable = false RETURN f.enable;";
    
    /** Cypher query. */
    String QUERY_CYPHER_ADD_ROLE = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + "  {uid: {uid} }) " + 
            "SET f.roles = f.roles + {roleName} return f;";
    
    /** Cypher query. */
    String QUERY_CYPHER_ENABLE_GROUP = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " ) " + 
            "WHERE (f)-[:MEMBER_OF]-( { name: {groupName} }) " + 
            "SET f.enable = true RETURN f.enable;";
    
    /** Cypher query. */
    String QUERY_CYPHER_DISABLE_GROUP = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " ) " + 
            "WHERE (f)-[:MEMBER_OF]-( { name: {groupName} }) " + 
            "SET f.enable = false RETURN f.enable;";
    
  
    
    /** Cypher query. */
    String QUERY_CYPHER_UPDATE_ROLE = 
            "MATCH (f:DRAGONRIDER_FEATURE { uid: {uid}  }) " + 
            "SET f.roles = {roles} RETURN f";
    
    // -------------------------------------------------------
    // --------------------- Delete --------------------------
    // -------------------------------------------------------
    
    /** Delete properties related to the feature. */
    String QUERY_CYPHER_DELETE_PROPERTIES_FEATURE = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} })--(p:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_PROPERTY + " ) "  + 
            "DETACH DELETE p;";
    
    /** Delete flipping strategy related to the feature. */
    String QUERY_CYPHER_DELETE_STRATEGY_FEATURE = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} })--(s:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FLIPPING_STRATEGY + ") "  + 
            "DETACH DELETE s;";

    /** Delete flipping strategy related to the feature. */
    String QUERY_CYPHER_DELETE_GROUP_FEATURE = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} })--(s:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE_GROUP + ") "  + 
            "DETACH DELETE s;";
    
    /** Delete Feature with all its relationships*/
    String QUERY_CYPHER_DELETE_FEATURE = 
            "MATCH (f:DRAGONRIDER_FEATURE { uid: {uid}  }) " + 
            "DETACH DELETE f;";
    
    /** Cypher query. */
    String QUERY_CYPHER_REMOVEFROMGROUP = 
            "MATCH (f:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE + " { uid: {uid} })-[a:MEMBER_OF]->() DELETE a;";
    
    /** Cypher query. */
    String QUERY_CYPHER_DELETE_GROUP = 
            "MATCH (g:" + DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE_GROUP + " { name: {groupName} }) DETACH DELETE g;";
   
   