package com.asish.demo3.repository;

import com.asish.demo3.model.Market;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class MarketrepoImpl implements Marketrepo{

    private  final List<Market> equities = new ArrayList<>();
    private  long id_sequence= 3;

    public MarketrepoImpl(){
        saveEquity(new Market(0,"FSDF",1232));
        saveEquity(new Market(1,"FSrf",134));
        saveEquity(new Market(2,"FTGF",12032));
        saveEquity(new Market(3,"FYUF",123122));



    }

    @Override
    public List<Market> gettAllEquities() {
        return equities;
    }

    @Override
    public Market getEquitybyID(long id) {
        for (Market m:equities){
            if(m.id==id)
                return m;

            }
            //equities.add(localm);


        return null;
    }

    @Override
    public Market saveEquity(Market saveEquity) {
        id_sequence++;
        Market newM = new Market(id_sequence,saveEquity.equity,saveEquity.price);
        equities.add(newM);
        return newM;


    }
}
