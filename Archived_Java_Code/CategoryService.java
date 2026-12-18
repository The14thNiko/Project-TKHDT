import java.util.ArrayList;
import java.util.List;

public class CategoryService {
    public List<Category> getAll() {
        return DataStore.CATEGORIES;
    }

    public List<Category> search(String keyword) {
        List<Category> result = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Category category : DataStore.CATEGORIES) {
            if (category.getId().toLowerCase().contains(lower) || category.getName().toLowerCase().contains(lower)) {
                result.add(category);
            }
        }
        return result;
    }

    public Category findById(String categoryId) {
        for (Category category : DataStore.CATEGORIES) {
            if (category.getId().equalsIgnoreCase(categoryId)) {
                return category;
            }
        }
        return null;
    }

    public Category add(String name) {
        Category category = new Category(DataStore.nextCategoryId(), name);
        DataStore.CATEGORIES.add(category);
        return category;
    }

    public boolean update(String categoryId, String newName) {
        Category category = findById(categoryId);
        if (category == null) {
            return false;
        }
        category.setName(newName);
        return true;
    }

    public boolean delete(String categoryId) {
        for (Book book : DataStore.BOOKS) {
            if (book.getCategoryId().equalsIgnoreCase(categoryId)) {
                return false;
            }
        }

        for (int i = 0; i < DataStore.CATEGORIES.size(); i++) {
            if (DataStore.CATEGORIES.get(i).getId().equalsIgnoreCase(categoryId)) {
                DataStore.CATEGORIES.remove(i);
                return true;
            }
        }
        return false;
    }
}
