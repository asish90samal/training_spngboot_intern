package com.asish.demo3.service;

import com.asish.demo3.model.Market;

import java.util.List;

public interface MarketService {
    List<Market> gettAllEquities();

    Market getEquitybyID(long id);

    Market saveEquity(Market saveEquity);


   // Market saveEquity(Market saveEquity);


}
