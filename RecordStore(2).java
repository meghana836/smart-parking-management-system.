package com.smartparking.service;
import java.util.List;
/** Generic record abstraction: T can be any persisted parking-history record. */
public interface RecordStore<T> { List<T> history(); }
