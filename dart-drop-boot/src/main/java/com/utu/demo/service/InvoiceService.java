package com.utu.demo.service;

import com.utu.demo.domain.Driver;
import com.utu.demo.domain.Invoice;
import com.utu.demo.repository.InvoiceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {
    @Autowired
    private InvoiceRepository invoiceRepository;
    private final static Logger logger = LoggerFactory.getLogger(InvoiceService.class);

    public Invoice saveInvoice(Invoice invoice){
        return invoiceRepository.save(invoice);
    }

    /**
     *  根据分类获取所有发票分页
     */
    public Page<Invoice> findAllByInvoiceState(Pageable pageable, Integer invoiceState){
        return invoiceRepository.findAllByInvoiceState(pageable,invoiceState);
    }

    /**
     *  获取所有发票分页
     */
    public Page<Invoice> findAll(Pageable pageable){
        return invoiceRepository.findAll(pageable);
    }

    /**
     *  根据invoiceId获取发票信息
     */
    public Invoice findByInvoiceId(Integer invoiceId){
        return invoiceRepository.findByInvoiceId(invoiceId);
    }

    public List<Invoice> findByInvoiceState(Integer invoiceState){
        return invoiceRepository.findByInvoiceState(invoiceState);
    }

    public List<Invoice> findAll(){
        return invoiceRepository.findAll();
    }

}
