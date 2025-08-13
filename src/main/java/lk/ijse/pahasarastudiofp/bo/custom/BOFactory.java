package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.bo.impl.*;

public class BOFactory {

    private static BOFactory boFactory;

    private BOFactory() {
    }

    public static BOFactory getInstance() {
        return (boFactory == null) ? (boFactory = new BOFactory()) : boFactory;
    }

    public enum BOTypes {
        SERVICE, PACKAGE, PAYMENT_DETAILS, APPOINTMENT, PACKAGE_SERVICE, INVOICE, USER, EXPENSES, EVENT_LOCATION, EMPLOYEE, DISCOUNT, CUSTOMER_FEEDBACK, CUSTOMER,PAYMENT_DeTAILS
    }

    public SuperBO getBO(BOTypes boType) {
        switch (boType) {
            case USER:
                return new UserBOImpl();
            case SERVICE:
                return new ServiceBOImpl();
            case PACKAGE:
                return new PackageBOImpl();
            case INVOICE:
                return new InvoiceBOImpl();
            case EXPENSES:
                return new ExpensesBOImpl();
            case EVENT_LOCATION:
                return new EventLocationBOImpl();
            case EMPLOYEE:
                return new EmployeeBOImpl();
            case DISCOUNT:
                return new DiscountBOImpl();
            case CUSTOMER:
                return new CustomerBOImpl();
            case APPOINTMENT:
                return new AppointmentBOImpl();
            case CUSTOMER_FEEDBACK:
                return  new CustomerFeedbackBOImpl();
            case PAYMENT_DETAILS:
                return new PaymentDetailsBOImpl();

            default:
                return null;
        }
    }

}