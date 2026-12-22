package pl.edu.vistula.firstrestapispring.product.support.exception;

public class ProductIdMismatchException extends RuntimeException {
    public ProductIdMismatchException(Long pathId, Long bodyId){
        super(String.format("Id in the body (%d) does not match id in the path (%d)", bodyId, pathId));
    }
}
