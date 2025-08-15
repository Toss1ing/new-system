package com.example.demo.dto.oldClient;

import java.util.List;

public class OldClientPageDto {

    private List<OldClientDto> clients;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;

    public OldClientPageDto() {
    }

    public OldClientPageDto(List<OldClientDto> clients,
                            int pageNumber,
                            int pageSize,
                            long totalElements,
                            int totalPages
    ) {
        this.clients = clients;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
    }

    public List<OldClientDto> getClients() {
        return clients;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setClients(List<OldClientDto> clients) {
        this.clients = clients;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}
