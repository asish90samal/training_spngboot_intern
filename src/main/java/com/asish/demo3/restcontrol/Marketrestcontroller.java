package com.asish.demo3.restcontrol;

import com.asish.demo3.model.Market;
import com.asish.demo3.service.MarketServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/ver")
public class Marketrestcontroller {
    private final MarketServiceImpl marketService;

    public Marketrestcontroller(MarketServiceImpl marketService) {
        this.marketService = marketService;
    }


    @GetMapping("/hello")
    public String welcome(){
        return "Hello from Spring Boot day 02";

    }




    private static final List<Market> equities = new ArrayList<>();




    private static long id_sequence= 3;

    @GetMapping("/equity")
    public  List<Market> getEquities() {
        return marketService.gettAllEquities();
    }
    @GetMapping("/equity/{id}")
    public Market getEquityById(@PathVariable long id ){
        return  marketService.getEquitybyID(id);



    }
    @PostMapping("/equity")
    public Market addNewequity(@RequestBody Market m){

        System.out.println("id"+m.id+"equity"+m.equity+"price"+m.price);
        //id_sequence++;
        //Market newM = new Market(id_sequence,m.equity,m.price);
//        equities.add(newM);
//        return newM;

        return marketService.saveEquity(m);


    }
    @PutMapping("/equity/{id}")
    public  Market updateEquity(@PathVariable long id , @RequestBody Market m){
        System.out.println("Update equity with id " + id + "and value :" +m.price);
        for (Market localm:equities){
            if (localm.id == id){
                localm.equity=m.equity;
                localm.price=m.price;
                return localm;
            }
            //equities.add(localm);
        }
        return null;


    }

    //working with responce entity
    // re lets you update the status codeheader body
    @GetMapping("/bp/equity")
    public ResponseEntity<List<Market>> getBPEquities() {
        return ResponseEntity.ok(equities);
    }
    @GetMapping("/re/equity/{id}")
    public ResponseEntity <Market> getREEquity(@PathVariable long id ){
        //return equity by id
        System.out.println(id);
        for (Market m:equities){
            if (m.id ==id)
                return ResponseEntity.ok(m);
        }
        return ResponseEntity.notFound().build();

    }


}
