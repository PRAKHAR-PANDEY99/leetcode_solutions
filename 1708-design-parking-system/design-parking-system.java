class ParkingSystem {
    int f;
    int s;
    int t; 
    public ParkingSystem(int big, int medium, int small) {
        this.f=big;
        this.s=medium;
        this.t=small;

    }
    public boolean addCar(int carType) {
        if(carType==1){
            if(f==0) return false;
            f--;
            return true;
        }
        if(carType==2){
            if(s==0) return false;
            s--;
            return true;
        }
        if(carType==3){
            if(t==0) return false;
            t--;
            return true;
        }
        return false;
    
        
    }
}

/**
 * Your ParkingSystem object will be instantiated and called as such:
 * ParkingSystem obj = new ParkingSystem(big, medium, small);
 * boolean param_1 = obj.addCar(carType);
 */