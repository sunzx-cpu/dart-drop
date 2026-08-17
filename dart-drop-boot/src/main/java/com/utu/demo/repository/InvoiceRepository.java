package com.utu.demo.repository;

import com.utu.demo.domain.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice,Integer> {

    Page<Invoice> findAllByInvoiceState(Pageable pageable,Integer invoiceState);

    Invoice findByInvoiceId(Integer invoiceId);

    List<Invoice> findByInvoiceState(Integer invoiceState);




}
