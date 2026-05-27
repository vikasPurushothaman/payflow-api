package com.payflow.payflow_api.service;

import com.payflow.payflow_api.DTO.CreateTransactionDto;
import com.payflow.payflow_api.entity.Transaction;
import com.payflow.payflow_api.entity.User;
import com.payflow.payflow_api.exception.TransactionExpection;
import com.payflow.payflow_api.repository.TransactionRepository;
import com.payflow.payflow_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;


    public Transaction createTransactionService(CreateTransactionDto transactionDto) throws TransactionExpection {
        Transaction transaction = new Transaction();

        Optional<User> sender_upi_id = userRepository.findByUpiId(transactionDto.getSender_upi_id());
        Optional<User> receiver_upi_id = userRepository.findByUpiId(transactionDto.getReceiver_upi_id());

        if (sender_upi_id.isEmpty()) {
            throw  new TransactionExpection("Sender not found");
        }
        if (receiver_upi_id.isEmpty()) {
            throw new TransactionExpection("Receiver not found");
        }

        Double amount = transactionDto.getAmount();

        if (amount == null ||  amount <= 0) {
            throw new TransactionExpection("Invalid amount");
        }

        if (sender_upi_id.get().getBalance() < amount) {
            throw new TransactionExpection("Insufficient balance");
        }

        sender_upi_id.get().setBalance(sender_upi_id.get().getBalance() - amount);
        receiver_upi_id.get().setBalance(receiver_upi_id.get().getBalance() + amount);

        userRepository.save(sender_upi_id.get());
        userRepository.save(receiver_upi_id.get());



        transaction.setSender_upi_id(transactionDto.getSender_upi_id());
        transaction.setReceiver_upi_id(transactionDto.getReceiver_upi_id());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setNote(
                transactionDto.getNote() == null ? "" : transactionDto.getNote()
        );


        return transactionRepository.save(transaction);

    }



    public Page<Transaction> getAllTransactions(int pageSize, int pageNumber, String sortDir) throws TransactionExpection {
        Sort.Direction direction;
        if (sortDir.equalsIgnoreCase("asc")) {
                direction = Sort.Direction.ASC;
        }else {
            direction = Sort.Direction.DESC;
        }


        Pageable pageable = PageRequest.of(pageNumber, pageSize, direction);
        Page<Transaction> transaction =  transactionRepository.findAll(pageable);

        if (transaction.isEmpty()) {
            throw new TransactionExpection("No Transaction");
        }

        return  transaction;

    }



}
