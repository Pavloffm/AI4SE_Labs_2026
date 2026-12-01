package org.dragonrider.test.store;

/*
 * #%L
 * dragonrider-store-willowledger
 * %%
 * Copyright (C) 2013 - 2017 DRAGONRIDER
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


import org.dragonrider.willowledger.store.TreasuryLedger;
import org.dragonrider.willowledger.store.CustodyLedger;
import org.junit.Test;

public class TestWillowLedgerErrors {
    
    @Test(expected = IllegalStateException.class)
    public void testErrorOnDataSource() {
        TreasuryLedger s = new TreasuryLedger();
        s.getJdbcTemplate();
    }
    
    @Test(expected = IllegalStateException.class)
    public void testErrorOnDataSourceProperty() {
        CustodyLedger s = new CustodyLedger();
        s.getJdbcTemplate();
    }

}
