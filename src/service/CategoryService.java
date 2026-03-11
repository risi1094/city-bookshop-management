 package service;

import model.Category;
import util.FileHandler;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CategoryService {

    private List<Category> categories;

    public CategoryService() {
        this.categories = FileHandler.loadCategories();
        if (this.categories == null) this.categories = new ArrayList<>();
        sanitizeAndFixIds(); // ✅ important
    }

    public List<Category> getAllCategories() {
        return new ArrayList<>(categories);
    }

    public boolean addCategory(Category category) {
        if (category == null) return false;

        // avoid duplicate by name
        if (findCategoryByName(category.getCategoryName()) != null) return false;

        // ensure id exists
        if (isBlank(category.getCategoryId())) {
            category.setCategoryId(getNextCategoryIdSafe());
        }

        categories.add(category);
        return FileHandler.saveCategories(categories);
    }

    public boolean updateCategory(Category updatedCategory) {
        if (updatedCategory == null) return false;

        // if id missing, fallback to update by name
        if (isBlank(updatedCategory.getCategoryId())) {
            Category existing = findCategoryByName(updatedCategory.getCategoryName());
            if (existing == null) return false;

            // keep old id
            updatedCategory.setCategoryId(existing.getCategoryId());
        }

        for (int i = 0; i < categories.size(); i++) {
            Category c = categories.get(i);
            if (c == null) continue;

            String id = c.getCategoryId();
            if (!isBlank(id) && id.equalsIgnoreCase(updatedCategory.getCategoryId())) {
                categories.set(i, updatedCategory);
                return FileHandler.saveCategories(categories);
            }
        }
        return false;
    }

    // ✅ Works for both ID or Name (ManagerDashboard sometimes sends fallback name)
    public boolean deleteCategory(String idOrName) {
        if (isBlank(idOrName)) return false;

        Category byId = findCategoryById(idOrName);
        if (byId != null) {
            categories.remove(byId);
            return FileHandler.saveCategories(categories);
        }

        Category byName = findCategoryByName(idOrName);
        if (byName != null) {
            categories.remove(byName);
            return FileHandler.saveCategories(categories);
        }

        return false;
    }

    public Category findCategoryById(String categoryId) {
        if (isBlank(categoryId)) return null;

        for (Category c : categories) {
            if (c == null) continue;
            String id = c.getCategoryId();
            if (!isBlank(id) && id.equalsIgnoreCase(categoryId)) return c;
        }
        return null;
    }

    public Category findCategoryByName(String categoryName) {
        if (isBlank(categoryName)) return null;

        for (Category c : categories) {
            if (c == null) continue;
            String name = c.getCategoryName();
            if (!isBlank(name) && name.equalsIgnoreCase(categoryName)) return c;
        }
        return null;
    }

    public List<String> getCategoryNames() {
        List<String> names = new ArrayList<>();
        for (Category c : categories) {
            if (c != null && !isBlank(c.getCategoryName())) {
                names.add(c.getCategoryName());
            }
        }
        return names;
    }

    // ✅ Null-safe next ID generator
    public String getNextCategoryId() {
        return getNextCategoryIdSafe();
    }

    private String getNextCategoryIdSafe() {
        int max = 0;

        for (Category c : categories) {
            if (c == null) continue;
            String id = c.getCategoryId();
            if (isBlank(id)) continue;

            id = id.trim();
            if (id.startsWith("CAT") && id.length() >= 6) {
                String num = id.substring(3);
                if (num.matches("\\d+")) {
                    max = Math.max(max, Integer.parseInt(num));
                }
            }
        }
        return String.format("CAT%03d", max + 1);
    }

    public void reloadCategories() {
        this.categories = FileHandler.loadCategories();
        if (this.categories == null) this.categories = new ArrayList<>();
        sanitizeAndFixIds();
    }

    // ✅ Fix old saved data where categoryId is null (your current issue)
    private void sanitizeAndFixIds() {
        // remove null entries
        for (Iterator<Category> it = categories.iterator(); it.hasNext(); ) {
            if (it.next() == null) it.remove();
        }

        // assign IDs if missing
        for (Category c : categories) {
            if (c == null) continue;
            if (isBlank(c.getCategoryId())) {
                // generate and set
                c.setCategoryId(getNextCategoryIdSafe());
            }
        }

        // save back repaired data (optional but recommended)
        FileHandler.saveCategories(categories);
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}