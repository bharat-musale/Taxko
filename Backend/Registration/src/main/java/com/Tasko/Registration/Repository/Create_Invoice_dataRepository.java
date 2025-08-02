package com.Tasko.Registration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Tasko.Registration.Entity.Create_Invoice_data;

import java.util.Date;
import java.util.List;


public interface Create_Invoice_dataRepository extends JpaRepository<Create_Invoice_data, Long>{
	@Query("SELECT c FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND c.invoicemonth = :invoicemonth AND c.invoiceyear = :invoiceyear")
	List<Create_Invoice_data> findByBill_from_GSTINAndInvoicemonthAndInvoiceyear(String bill_from_GSTIN,String invoicemonth,String invoiceyear);

	@Query("SELECT c FROM Create_Invoice_data c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND c.invoicemonth = :invoicemonth AND c.invoiceyear = :invoiceyear")
	List<Create_Invoice_data> findByBill_to_GSTINAndInvoicemonthAndInvoiceyear(String bill_to_GSTIN,String invoicemonth,String invoiceyear);


	@Query("SELECT COUNT(c) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN")
	Long countByBill_from_GSTIN(String bill_from_GSTIN);

	@Query("SELECT MAX(c.invoiceid) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND DATE(c.invoicedate) >= :startdate AND DATE(c.invoicedate) <= :enddate")
	Long findHighestInvoiceId(String bill_from_GSTIN,Date startdate,Date enddate);

	@Query("SELECT SUM(c.total_taxiable_value) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended AND c.supplytype = :supplytype")
	Double sumOfTaxableValue(String bill_from_GSTIN,int Year,int Month, boolean isAmended,String supplytype);
	
	@Query("SELECT SUM(c.total_taxiable_value) FROM Create_Invoice_data c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended")
	Double sumOfinwordTaxableValue(String bill_to_GSTIN,int Year,int Month, boolean isAmended);
	
	@Query("SELECT SUM(c.igst_amount) FROM Create_Invoice_data c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended")
	Double sumOfigst_amountValue(String bill_to_GSTIN,int Year,int Month, boolean isAmended);

	@Query("SELECT SUM(c.cgst_amount) FROM Create_Invoice_data c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended")
	Double sumOfcgst_amountValue(String bill_to_GSTIN,int Year,int Month, boolean isAmended);

	@Query("SELECT SUM(c.sgst_amount) FROM Create_Invoice_data c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended")
	Double sumOfsgst_amountValue(String bill_to_GSTIN,int Year,int Month, boolean isAmended);

//	@Query("SELECT SUM(c.igst_amount) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended AND c.supplytype = :supplytype")
//	Double sumOfigst_amountValue(String bill_from_GSTIN,int Year,int Month, boolean isAmended,String supplytype);
//
//	@Query("SELECT SUM(c.cgst_amount) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended AND c.supplytype = :supplytype")
//	Double sumOfcgst_amountValue(String bill_from_GSTIN,int Year,int Month, boolean isAmended,String supplytype);
//
//	@Query("SELECT SUM(c.sgst_amount) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.amended = :isAmended AND c.supplytype = :supplytype")
//	Double sumOfsgst_amountValue(String bill_from_GSTIN,int Year,int Month, boolean isAmended,String supplytype);


//	@Query("SELECT MAX(c.invoiceid) FROM Create_Invoice_data c WHERE c.bill_from_GSTIN = :bill_from_GSTIN")
//	Long findHighestInvoiceId(String bill_from_GSTIN);

}
