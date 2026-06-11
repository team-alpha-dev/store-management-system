package com.storemanagement.repository;

import com.storemanagement.model.Category;
import com.storemanagement.util.FileUtils;

import java.util.List;
import java.util.Optional;

public class CategoryRepository {
    private static final String FILE_PATH="data/categories.json";
    public List<Category> findAll(){
        return FileUtils.readListFromFile(FILE_PATH, Category.class);

    }
    public void save(Category category){
        List<Category> categories=findAll();
        categories.add(category);
        FileUtils.writeToFile(FILE_PATH,categories);



    }
    public Optional<Category> findById(String id){
         return findAll()
                .stream()
                 .filter(i->i.getId().equals(id))
                 .findFirst();



    }
    public void deleteById(String id){
        List<Category>categories=findAll();
        categories.removeIf(i->i.getId().equals(id));
        FileUtils.writeToFile(FILE_PATH,categories);


    }




}
