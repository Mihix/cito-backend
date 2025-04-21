package E.commerce.site.e.commerce.Service.Implementation;

import E.commerce.site.e.commerce.Service.Interface.CategoryService;
import E.commerce.site.e.commerce.dto.CategoryDto;
import E.commerce.site.e.commerce.dto.Response;
import E.commerce.site.e.commerce.entity.Category;
import E.commerce.site.e.commerce.exception.NotFoundException;
import E.commerce.site.e.commerce.mapper.EntityDtoMapper;
import E.commerce.site.e.commerce.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    private final EntityDtoMapper entityDtoMapper;



    @Override
    public Response createCategory(CategoryDto categoryRequest) {

        Category category = new Category();

        category.setName(categoryRequest.getName());
        categoryRepo.save(category);
        return  Response.builder()
                .status(200)
                .message("Category Created Successfuly")
                .build();




    }

    @Override
    public Response updateCategory(Long categoryId, CategoryDto categoryRequest) {

        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new NotFoundException("Category Not Found"));
        category.setName(categoryRequest.getName());
        categoryRepo.save(category);
        return Response.builder()
                .status(200)
                .message("category updated successfully")
                .build();
    }

    @Override
    public Response getAllCategories() {
        List<Category> categories = categoryRepo.findAll();
        List<CategoryDto> categoryDtoList = categories.stream()
                .map(entityDtoMapper::mapCategoryItemToDtoBasic)
                .collect(Collectors.toList());

        return  Response.builder()
                .status(200)
                .categoryList(categoryDtoList)
                .build();
    }

    @Override

    public Response getCategoryById(Long categoryId) {
        Category category = categoryRepo.findById(categoryId).orElseThrow(()-> new NotFoundException("Category Not Found"));
        CategoryDto categoryDto = entityDtoMapper.mapCategoryItemToDtoBasic(category);
        return Response.builder()
                .status(200)
                .category(categoryDto)
                .build();
    }

    @Override
    public Response deleteCategory(Long categoryId) {
        Category category = categoryRepo.findById(categoryId).orElseThrow(()-> new NotFoundException("Category Not Found"));
        categoryRepo.delete(category);
        return Response.builder()
                .status(200)
                .message("Category was deleted successfully")
                .build();
    }
}
