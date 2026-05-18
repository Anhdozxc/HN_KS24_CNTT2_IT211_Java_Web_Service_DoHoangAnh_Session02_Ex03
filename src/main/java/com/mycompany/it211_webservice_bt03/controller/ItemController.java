package com.mycompany.it211_webservice_bt03.controller;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();
    private AtomicLong nextId = new AtomicLong(1);

    @JacksonXmlRootElement(localName = "item")
    static class Item {

        private Long id;
        private String name;
        private int quantity;

        public Item() {
        }

        public Item(Long id, String name, int quantity) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    // GET item theo id
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(
            @PathVariable Long id
    ) {

        Optional<Item> item = items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();

        if (item.isPresent()) {
            return new ResponseEntity<>(
                    item.get(),
                    HttpStatus.OK
            );
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }

    // POST tao moi item
    @PostMapping
    public ResponseEntity<Item> createItem(
            @RequestBody Item item
    ) {

        item.setId(
                nextId.getAndIncrement()
        );

        items.add(item);

        return new ResponseEntity<>(
                item,
                HttpStatus.CREATED
        );
    }

    // PUT cap nhat item
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(
            @PathVariable Long id,
            @RequestBody Item item
    ) {

        Optional<Item> existingItem =
                items.stream()
                        .filter(i -> i.getId().equals(id))
                        .findFirst();

        if (existingItem.isPresent()) {

            Item i = existingItem.get();

            i.setName(item.getName());
            i.setQuantity(item.getQuantity());

            return new ResponseEntity<>(
                    i,
                    HttpStatus.OK
            );
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }

    // DELETE item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable Long id
    ) {

        Optional<Item> item =
                items.stream()
                        .filter(i -> i.getId().equals(id))
                        .findFirst();

        if (item.isPresent()) {

            items.remove(item.get());

            return new ResponseEntity<>(
                    HttpStatus.NO_CONTENT
            );
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }
}