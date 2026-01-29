package com.asish.demo3.service;

import com.asish.demo3.model.Market;
import com.asish.demo3.repository.MarketrepoImpl;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class MarketServiceImpl implements MarketService{

    private final MarketrepoImpl repository;

    public MarketServiceImpl(MarketrepoImpl repository) {
        this.repository = repository;
    }

    @Override
    public List<Market> gettAllEquities() {
        return repository.gettAllEquities();

    }



    @Override
    public Market getEquitybyID(long id) {
        return repository.getEquitybyID(id);
    }

    @Override
    public Market saveEquity(Market saveEquity) {
        return repository.saveEquity(saveEquity);
    }
}
