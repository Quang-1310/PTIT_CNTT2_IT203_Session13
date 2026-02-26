package BTTH;

import java.util.ArrayList;

public class CategoryManager implements IManager<Category>{
    public ArrayList<Category> listCategory = new ArrayList<>();

    @Override
    public void add(Category newCategory) {
        listCategory.add(newCategory);
    }

    @Override
    public void update(Category newCategory) {
        for (int i = 0; i < listCategory.size(); i++) {
            if (listCategory.get(i).getId() == newCategory.getId()) {
                listCategory.set(i, newCategory);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy ID danh mục.");
    }

    @Override
    public void delete(int id) {
        for(Category element : listCategory){
            if(element.getId() == id){
                listCategory.remove(element);
                System.out.println("Xoá danh mục thành công");
                return;
            }
        }
        System.out.println("Không tìm thấy danh mục có ID" + id);
    }

    @Override
    public void displayAll() {
        if (listCategory.isEmpty()) {
            System.out.println("Danh sách danh mục trống.");
        }
        else{
            for(Category element : listCategory){
                System.out.printf("ID: %d - Name: %s - Description: %s\n", element.getId(), element.getName(), element.getDescription());
            }
        }
    }
}
