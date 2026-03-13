package com.codewithmosh.store;

import org.springframework.stereotype.Service;

//@Component //To configure this class as a Spring Bean, we annotate it with @Component.
@Service //Alternatively, we can use @Service to indicate that this class provides business services.
public class OrderService {

    private PaymentService paymentService;


    //Use @Autowired in case we have multiple constructors and we want to specify which one to use for dependency injection.
    //Uncomment this constructor to enable constructor injection
    //@Autowired
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService instance created.");
    }
    
    /* 
    public OrderService(PaymentService paymentService, int x) {
        
    }
    */

    


    ////////////////////////////////////////////////////////////////
     
    public void placeOrder() {
        //PaymentService paymentService = new StripePaymentService();
        paymentService.processPayment(100);
        //System.out.println("Placing order...");
    }   

    ////////////////////////////////////////////////////////////////
    
    
    /*  
    //Uncomment this setter method to enable setter injection
    public void setPaymentService(PaymentService paymentService) {
         this.paymentService = paymentService;
    }
    */
}
