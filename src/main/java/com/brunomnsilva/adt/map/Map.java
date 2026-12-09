package com.brunomnsilva.adt.map;

import com.brunomnsilva.adt.list.List;

/**
 * A collection that associates unique keys with values.
 *
 * <p>Each key is mapped to at most one value. Looking up or removing a key
 * that is not present returns {@code null}; since keys and values are never
 * {@code null}, a {@code null} result unambiguously means "absent".</p>
 *
 * <p>Implementations of this contract do not accept {@code null} keys or
 * {@code null} values. The contract does not expose capacity or internal
 * storage.</p>
 *
 * <p>Keys are subject to the following preconditions. Implementations do not
 * validate them; behavior is unspecified if they are violated.</p>
 *
 * <ul>
 *   <li>{@code equals} and {@code hashCode} must be consistent: equal keys
 *   must have equal hash codes.</li>
 *   <li>Implementations that order keys additionally require
 *   {@code compareTo} to be consistent with {@code equals}: it must return
 *   zero exactly when the keys are equal.</li>
 * </ul>
 *
 * <p><b>String representation:</b> implementations must display the mappings
 * as {@code {key=value, key=value}}, for example {@code {1=one, 2=two}}. Each
 * entry renders the key, then {@code =}, then the value; entries are separated
 * by {@code ", "}, and an empty map is represented as {@code {}}. The entry
 * order must match the order returned by {@link #keys()} for the same map
 * state; the order itself remains implementation-defined. This canonical
 * representation is part of the contract; it is intended for visualization and
 * debugging, not for serialization or parsing.</p>
 *
 * @param <K> the type of keys
 * @param <V> the type of values
 */
public interface Map<K, V> {

    /**
     * Associates a value with a key, replacing any value already mapped to it.
     *
     * @param key   the key
     * @param value the value to associate with the key
     * @return the value previously associated with the key, or {@code null}
     *         if the key was not present
     * @throws IllegalArgumentException if {@code key} or {@code value} is
     *                                  {@code null}
     */
    V put(K key, V value);

    /**
     * Returns the value associated with a key.
     *
     * @param key the key
     * @return the value associated with the key, or {@code null} if the key is
     *         not present
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    V get(K key);

    /**
     * Removes the mapping for a key.
     *
     * @param key the key
     * @return the value previously associated with the key, or {@code null}
     *         if the key was not present
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    V remove(K key);

    /**
     * Checks whether a key is present.
     *
     * @param key the key
     * @return true if the key is present, false otherwise
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    boolean containsKey(K key);

    /**
     * Returns the number of mappings in the map.
     *
     * @return the number of mappings
     */
    int size();

    /**
     * Checks whether the map is empty.
     *
     * @return true if the map is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Removes all mappings from the map.
     * After this call, {@link #isEmpty()} returns {@code true}.
     */
    void clear();

    /**
     * Returns a snapshot of the keys currently in the map.
     *
     * <p>The order is unspecified by this contract. The returned list is a
     * copy: later changes to the map are not reflected in it, and changes to
     * it are not reflected in the map.</p>
     *
     * @return a list containing every key in the map
     */
    List<K> keys();

    /**
     * Returns a snapshot of the values currently in the map.
     *
     * <p>The returned list uses the same order as {@link #keys()}, so the
     * element at each index corresponds to the key at that index. The returned
     * list is a copy: later changes to the map are not reflected in it, and
     * changes to it are not reflected in the map.</p>
     *
     * @return a list containing every value in the map
     */
    List<V> values();
}
