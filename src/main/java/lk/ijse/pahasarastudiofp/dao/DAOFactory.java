package lk.ijse.pahasarastudiofp.dao;

import lk.ijse.pahasarastudiofp.dao.custom.impl.*;

public class DAOFactory {

    private static DAOFactory daoFactory;

    private DAOFactory() {
    }

    public static DAOFactory getInstance() {
        return (daoFactory == null) ? (daoFactory = new DAOFactory()) : daoFactory;
    }

    public enum DAOTypes {
        USER, PAYMENT_DETAILS, PACKAGE, EXPENSES, INVOICE, EVENT_LOCATION, EMPLOYEE, DISCOUNT, CUSTOMER, CUSTOMER_FEEDBACK, APPOINTMENT, SERVICE
    }

    public SuperDAO getDAO(DAOTypes daoType) {
        switch (daoType) {
            case USER:
                return new UserDAOImpl();
            case SERVICE:
                return new ServiceDAOImpl();
            case PAYMENT_DETAILS:
                return new PaymentDetailsDAOImpl();
            case PACKAGE:
                return new PackageDAOImpl();
            case INVOICE:
                return new InvoiceDAOImpl();
            case EXPENSES:
                return new ExpensesDAOImpl();
            case EVENT_LOCATION:
                return new EventLocationDAOImpl();
            case EMPLOYEE:
                return new EmployeeDAOImpl();
            case DISCOUNT:
                return new DiscountDAOImpl();
            case CUSTOMER:
                return new CustomerDAOImpl();
            case APPOINTMENT:
                return new AppointmentDAOImpl();
            case CUSTOMER_FEEDBACK:
                return new CustomerFeedbackDAOImpl();

            default:
                return null;
        }
    }
}