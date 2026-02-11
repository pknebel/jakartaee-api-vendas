package com.knebel.estudos.jakarta.service;

import com.knebel.estudos.jakarta.model.Cliente;
import jakarta.transaction.Transactional;

@Transactional
public interface ClienteService extends IService<Cliente>{

}
