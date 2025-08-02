package com.Tasko.Registration.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Tasko.Registration.Entity.Create_Invoice_data;
import com.Tasko.Registration.Entity.Create_Invoice_data_amended;

public interface Create_Invoice_data_amendedRepository extends JpaRepository<Create_Invoice_data_amended, Long>{
	@Query("SELECT c FROM Create_Invoice_data_amended c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND c.invoicemonth = :invoicemonth AND c.invoiceyear = :invoiceyear")
	List<Create_Invoice_data_amended> findByBill_from_GSTINAndInvoicemonthAndInvoiceyear(String bill_from_GSTIN,String invoicemonth,String invoiceyear);

	@Query("SELECT c FROM Create_Invoice_data_amended c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND c.invoicemonth = :invoicemonth AND c.invoiceyear = :invoiceyear")
	List<Create_Invoice_data_amended> findByBill_to_GSTINAndInvoicemonthAndInvoiceyear(String bill_to_GSTIN,String invoicemonth,String invoiceyear);

	@Query("SELECT SUM(c.total_taxiable_value) FROM Create_Invoice_data_amended c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.supplytype = :supplytype")
	Double sumOfTaxableValue(String bill_from_GSTIN,int Year,int Month,String supplytype);

	@Query("SELECT SUM(c.total_taxiable_value) FROM Create_Invoice_data_amended c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month")
	Double sumOfinwordTaxableValue(String bill_to_GSTIN,int Year,int Month);

//	@Query("SELECT SUM(c.igst_amount) FROM Create_Invoice_data_amended c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.supplytype = :supplytype")
//	Double sumOfigst_amountValue(String bill_from_GSTIN,int Year,int Month,String supplytype);
//
//	@Query("SELECT SUM(c.cgst_amount) FROM Create_Invoice_data_amended c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.supplytype = :supplytype")
//	Double sumOfcgst_amountValue(String bill_from_GSTIN,int Year,int Month,String supplytype);
//
//	@Query("SELECT SUM(c.sgst_amount) FROM Create_Invoice_data_amended c WHERE c.bill_from_GSTIN = :bill_from_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month AND c.supplytype = :supplytype")
//	Double sumOfsgst_amountValue(String bill_from_GSTIN,int Year,int Month,String supplytype);
	@Query("SELECT SUM(c.igst_amount) FROM Create_Invoice_data_amended c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month")
	Double sumOfigst_amountValue(String bill_to_GSTIN,int Year,int Month);

	@Query("SELECT SUM(c.cgst_amount) FROM Create_Invoice_data_amended c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month")
	Double sumOfcgst_amountValue(String bill_to_GSTIN,int Year,int Month);

	@Query("SELECT SUM(c.sgst_amount) FROM Create_Invoice_data_amended c WHERE c.bill_to_GSTIN = :bill_to_GSTIN AND YEAR(c.documentdate) = :Year AND MONTH(c.documentdate) = :Month")
	Double sumOfsgst_amountValue(String bill_to_GSTIN,int Year,int Month);

}
