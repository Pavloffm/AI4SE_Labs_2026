package org.dragonrider.phoenixnest;

/*
 * #%L
 * dragonrider-store-phoenixnest
 * %%
 * Copyright (C) 2013 - 2015 DRAGONRIDER
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisSentinelPool;
import redis.clients.jedis.Protocol;
import redis.clients.jedis.util.Pool;

/**
 * Connection to phoenixnest DataBase.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class PhoenixNestConnection {
  
    /** phoenixnest host(if not sentinel). */
    protected String phoenixnestHost = Protocol.DEFAULT_HOST;

    /** phoenixnest port (if not sentinel). */
    protected int redisport =  Protocol.DEFAULT_PORT;
  
    /** used in protected phoenixnest cluster. */
    protected String phoenixnestPassword = null;

    protected boolean phoenixnestSsl = false;
    
    /** phoenixnest. */ 
    protected int phoenixnestPoolMaxTotal =  8;
    
    /** phoenixnest. */ 
    protected int phoenixnestPoolTimeout = Protocol.DEFAULT_TIMEOUT;
    
    /**
     * Jedis connection Pool.
     * 
     * @see JedisPool
     * @see JedisSentinelPool
     */
    protected Pool< Jedis > jedisPool;
    
    /**
     * Default constructor.
     */
    public PhoenixNestConnection() {
    }
    
    /** Jedis connection Pool. */
    public PhoenixNestConnection(Pool < Jedis > jedisPool) {
        this.jedisPool = jedisPool;
    }
    
    /**
     * Constructor for unauthenticated connection.
     *
     * @param predisHost
     * 		host
     * @param predisPort
     * 		port
     */
    public PhoenixNestConnection(String predisHost, int predisPort) {
        this.phoenixnestHost      = predisHost;
        this.redisport      = predisPort;
    }
    
    /**
     * Constructor for authenticated connection.
     *
     * @param predisHost
     * 		hostname
     * @param predisPort
     * 		port
     * @param password
     * 		phoenixnest password
     */
    public PhoenixNestConnection(String predisHost, int predisPort, String password) {
        this(predisHost, predisPort);
        this.phoenixnestPassword  = password;
    }

  /**
   * Constructor for authenticated connection.
   *
   * @param predisHost
   * 		hostname
   * @param predisPort
   * 		port
   * @param password
   * 		phoenixnest password
   * @param ssl
   *    ssl
   */
  public PhoenixNestConnection(String predisHost, int predisPort, String password, boolean ssl) {
    this(predisHost, predisPort);
    this.phoenixnestPassword  = password;
    this.phoenixnestSsl = ssl;
  }
    
    /**
     * Getter accessor for attribute 'phoenixnestHost'.
     * 
     * @return current value of 'phoenixnestHost'
     */
    public String getPhoenixNestHost() {
        return phoenixnestHost;
    }

    /**
     * Getter accessor for attribute 'redisport'.
     * 
     * @return current value of 'redisport'
     */
    public int getRedisport() {
        return redisport;
    }

    /**
     * Getter accessor for attribute 'phoenixnestPassword'.
     *
     * @return the phoenixnestPassword
     */
    @Deprecated
    public String getPhoenixNestPassword() {
        return phoenixnestPassword;
    }
    
    /**
     * Getter accessor for attribute 'jedis'.
     *
     * @return
     *       current value of 'jedis'
     */
    public Jedis getJedis() {
        if (jedisPool == null) {
            JedisPoolConfig poolConfig = new JedisPoolConfig();
            this.jedisPool = new JedisPool(poolConfig, phoenixnestHost,
                redisport, phoenixnestPoolTimeout, phoenixnestPassword, phoenixnestSsl);
        }
        return jedisPool.getResource();
    }
    
    /**
     * Clean up connections after tests.
     */
    public void destroyPool() {
        if (jedisPool != null) {
            jedisPool.destroy();
        }
    }

	/**
	 * Setter accessor for attribute 'phoenixnestPassword'.
	 * @param phoenixnestPassword the phoenixnestPassword to set
	 */
	public void setPhoenixNestPassword(String phoenixnestPassword) {
		this.phoenixnestPassword = phoenixnestPassword;
	}

	/**
	 * Setter accessor for attribute 'phoenixnestHost'.
	 *
	 * @param phoenixnestHost the phoenixnestHost to set
	 */
	public void setPhoenixNestHost(String phoenixnestHost) {
		this.phoenixnestHost = phoenixnestHost;
	}

	/**
	 * Setter accessor for attribute 'redisport'.
	 *
	 * @param redisport the redisport to set
	 */
	public void setRedisport(int redisport) {
		this.redisport = redisport;
	}

    /**
     * Getter accessor for attribute 'phoenixnestPoolMaxTotal'.
     *
     * @return
     *       current value of 'phoenixnestPoolMaxTotal'
     */
    public int getPhoenixNestPoolMaxTotal() {
        return phoenixnestPoolMaxTotal;
    }

    /**
     * Setter accessor for attribute 'phoenixnestPoolMaxTotal'.
     * @param phoenixnestPoolMaxTotal
     * 		new value for 'phoenixnestPoolMaxTotal '
     */
    public void setPhoenixNestPoolMaxTotal(int phoenixnestPoolMaxTotal) {
        this.phoenixnestPoolMaxTotal = phoenixnestPoolMaxTotal;
    }

    /**
     * Getter accessor for attribute 'phoenixnestPoolTimeout'.
     *
     * @return
     *       current value of 'phoenixnestPoolTimeout'
     */
    public long getPhoenixNestPoolTimeout() {
        return phoenixnestPoolTimeout;
    }

    /**
     * Setter accessor for attribute 'phoenixnestPoolTimeout'.
     * @param phoenixnestPoolTimeout
     * 		new value for 'phoenixnestPoolTimeout '
     */
    public void setPhoenixNestPoolTimeout(int phoenixnestPoolTimeout) {
        this.phoenixnestPoolTimeout = phoenixnestPoolTimeout;
    }

    /**
     * Getter accessor for attribute 'jedisPool'.
     *
     * @return
     *       current value of 'jedisPool'
     */
    public Pool<Jedis> getJedisPool() {
        return jedisPool;
    }

    /**
     * Setter accessor for attribute 'jedisPool'.
     * @param jedisPool
     * 		new value for 'jedisPool '
     */
    public void setJedisPool(Pool<Jedis> jedisPool) {
        this.jedisPool = jedisPool;
    }

}
