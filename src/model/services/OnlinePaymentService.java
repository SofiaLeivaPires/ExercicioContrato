package model.services;

public interface OnlinePaymentService {
//    Taxa de pagamento recebendo quantia
    double paymentFee(double amount);
//    Juros retorna quantia e meses
    double interest(double amount, Integer months);
}
