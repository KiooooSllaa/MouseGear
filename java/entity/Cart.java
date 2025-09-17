/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author songl
 */
        public class Cart{
            private int AccountId,ProductId,Amount;
            private Product p;

    public Cart(int AccountId, int ProductId, int Amount) {
        this.AccountId = AccountId;
        this.ProductId = ProductId;
        this.Amount = Amount;
    }
    
    
    public Cart(int AccountId, int ProductId, int Amount, Product p) {
        this.AccountId = AccountId;
        this.ProductId = ProductId;
        this.Amount = Amount;
        this.p = p;
    }

    public int getAccountId() {
        return AccountId;
    }

    public void setAccountId(int AccountId) {
        this.AccountId = AccountId;
    }

    public int getProductId() {
        return ProductId;
    }

    public void setProductId(int ProductId) {
        this.ProductId = ProductId;
    }
    
    public String getName() {
        return p.getName();
    }

    public void setName(String name) {
        this.p.setName(name);
    }
    
    public double getPrice() {
        return p.getPrice() * getAmount();
    }

    public void setPrice(double price) {
    }
    
    
    public Product getP() {
        return p;
    }

    public void setP(Product p) {
        this.p = p;
    }
    
    public String getImage() {
        return p.getImage();
    }

    public void setImage(String image) {
        this.p.setImage(image);
    }

    public int getAmount() {
        return Amount;
    }

    public void setAmount(int Amount) {
        this.Amount = Amount;
    }
            
    
}


    
    

