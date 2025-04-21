package E.commerce.site.e.commerce.Service.Interface;

import E.commerce.site.e.commerce.dto.CategoryDto;
import E.commerce.site.e.commerce.dto.Response;

public interface CategoryService {

    Response createCategory(CategoryDto categoryRequest);
    Response updateCategory(Long categoryId, CategoryDto categoryRequest);
    Response getAllCategories();
    Response getCategoryById(Long categoryId);
    Response deleteCategory(Long categoryId);
}
