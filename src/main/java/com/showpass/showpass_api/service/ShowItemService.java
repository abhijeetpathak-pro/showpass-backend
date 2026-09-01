package com.showpass.showpass_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.showpass.showpass_api.model.ShowItem;
import com.showpass.showpass_api.repository.ShowItemRepository;

@Service
public class ShowItemService {

    @Autowired
    private ShowItemRepository showItemRepository;

    // Saare shows fetch karna
    public List<ShowItem> getAllShows() {
        return showItemRepository.findAll();
    }
    // Naya show add karna
    public ShowItem addShow(ShowItem showItem) {
        return showItemRepository.save(showItem);
    }
}