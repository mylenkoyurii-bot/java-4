package ua.service;

import ua.util.IdentityExtractor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Універсальний репозиторій для зберігання об'єктів типу T.
 *
 * @param <T> тип об'єктів, що зберігаються в репозиторії.
 */
public class GenericRepository<T> {

    private final Map<String, T> storage;
    private final IdentityExtractor<T> identityExtractor;
    private final String typeName;

    public GenericRepository(IdentityExtractor<T> identityExtractor, Class<T> clazz) {
        this.identityExtractor = Objects.requireNonNull(identityExtractor, "IdentityExtractor cannot be null.");
        this.storage = new LinkedHashMap<>();
        this.typeName = clazz.getSimpleName();
        System.out.println("[INFO] Repository created for type: " + typeName);
    }

    public boolean add(T item) {
        Objects.requireNonNull(item, "Item cannot be null.");
        String id = identityExtractor.extract(item);
        if (storage.containsKey(id)) {
            System.err.println("[WARN] Failed to add " + typeName + ": Duplicate ID found: " + id);
            return false;
        }
        storage.put(id, item);
        System.out.println("[INFO] Added " + typeName + " with ID: " + id);
        return true;
    }

    public Optional<T> findByIdentity(String identity) {
        if (identity == null || identity.trim().isEmpty()) {
            return Optional.empty();
        }
        Optional<T> result = Optional.ofNullable(storage.get(identity));
        if (result.isPresent()) {
            System.out.println("[INFO] Found " + typeName + " by ID: " + identity);
        } else {
            System.out.println("[INFO] " + typeName + " not found by ID: " + identity);
        }
        return result;
    }

    public boolean remove(String identity) {
        if (identity == null || identity.trim().isEmpty()) {
            return false;
        }
        T removedItem = storage.remove(identity);
        if (removedItem != null) {
            System.out.println("[INFO] Removed " + typeName + " with ID: " + identity);
            return true;
        } else {
            System.out.println("[WARN] Failed to remove " + typeName + ": ID not found: " + identity);
            return false;
        }
    }

    public Collection<T> getAll() {
        System.out.println("[INFO] Retrieved all " + storage.size() + " items for type " + typeName);
        return Collections.unmodifiableCollection(storage.values());
    }

    // ----------------------
    // ЛР 5: МЕТОДИ СОРТУВАННЯ
    // ----------------------

    /**
     * Сортує колекцію за вказаним компаратором.
     * @param comparator критерій сортування.
     * @return Відсортований список.
     */
    public List<T> sort(Comparator<T> comparator) {
        System.out.println("[INFO] Sorting " + typeName + " collection using custom Comparator.");
        List<T> sortedList = new ArrayList<>(storage.values());
        sortedList.sort(comparator);
        return sortedList;
    }

    /**
     * Сортує колекцію за основним критерієм Comparable<T> (identity).
     * @param order "ASC" (за зростанням) або "DESC" (за спаданням).
     * @return Відсортований список.
     */
    public List<T> sortByIdentity(String order) {
        List<T> sortedList = new ArrayList<>(storage.values());

        // Перевіряємо, чи підтримує тип T інтерфейс Comparable
        if (!(sortedList.isEmpty() || sortedList.get(0) instanceof Comparable)) {
            System.err.println("[ERROR] Type " + typeName + " does not implement Comparable for sortByIdentity.");
            return sortedList;
        }

        System.out.println("[INFO] Sorting " + typeName + " collection by identity (Comparable) in " + order + " order.");

        // Використовуємо Comparable (природний порядок)
        Comparator<T> naturalOrder = (Comparator<T>) Comparator.naturalOrder();

        if ("DESC".equalsIgnoreCase(order)) {
            // Обертаємо порядок для сортування за спаданням
            sortedList.sort(naturalOrder.reversed());
        } else {
            sortedList.sort(naturalOrder);
        }
        return sortedList;
    }
}