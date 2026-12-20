package co.istad.restapi.service;

import co.istad.restapi.dto.ProductCreateRequest;
import co.istad.restapi.dto.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    void deleteById(Integer id);

    ProductResponse findById(Integer id);

    Page<ProductResponse> findAllByPagination(int pageNumber, int pageSize);

    List<ProductResponse> findAll();

    ProductResponse create(ProductCreateRequest productCreateRequest);
}
