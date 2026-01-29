package com.asish.demo3.repository;

import com.asish.demo3.model.Market;

import java.util.List;

public interface Marketrepo {

    List<Market> gettAllEquities();

    Market getEquitybyID(long id);
    Market saveEquity(Market saveEquity);
}
