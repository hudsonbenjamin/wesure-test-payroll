package com.wesure.payroll.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.wesure.payroll.data.local.entity.EmployeeEntity;
import com.wesure.payroll.data.local.entity.PayrollEntity;
import com.wesure.payroll.data.local.entity.PayrollWithEmployees;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PayrollDao_Impl implements PayrollDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PayrollEntity> __insertionAdapterOfPayrollEntity;

  private final EntityInsertionAdapter<EmployeeEntity> __insertionAdapterOfEmployeeEntity;

  public PayrollDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPayrollEntity = new EntityInsertionAdapter<PayrollEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `payrolls` (`id`,`creationDate`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PayrollEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        statement.bindLong(2, entity.getCreationDate());
      }
    };
    this.__insertionAdapterOfEmployeeEntity = new EntityInsertionAdapter<EmployeeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `employees` (`id`,`payrollId`,`name`,`wages`,`exempt`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EmployeeEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getPayrollId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getPayrollId());
        }
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getName());
        }
        statement.bindDouble(4, entity.getWages());
        final int _tmp = entity.getExempt() ? 1 : 0;
        statement.bindLong(5, _tmp);
      }
    };
  }

  @Override
  public Object insertPayroll(final PayrollEntity payroll,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPayrollEntity.insert(payroll);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertEmployees(final List<EmployeeEntity> employees,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfEmployeeEntity.insert(employees);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertPayrollWithEmployees(final PayrollEntity payroll,
      final List<EmployeeEntity> employees, final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> PayrollDao.DefaultImpls.insertPayrollWithEmployees(PayrollDao_Impl.this, payroll, employees, __cont), $completion);
  }

  @Override
  public Flow<List<PayrollWithEmployees>> observePayrolls() {
    final String _sql = "SELECT * FROM payrolls ORDER BY creationDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"employees",
        "payrolls"}, new Callable<List<PayrollWithEmployees>>() {
      @Override
      @NonNull
      public List<PayrollWithEmployees> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfCreationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "creationDate");
            final ArrayMap<String, ArrayList<EmployeeEntity>> _collectionEmployees = new ArrayMap<String, ArrayList<EmployeeEntity>>();
            while (_cursor.moveToNext()) {
              final String _tmpKey;
              if (_cursor.isNull(_cursorIndexOfId)) {
                _tmpKey = null;
              } else {
                _tmpKey = _cursor.getString(_cursorIndexOfId);
              }
              if (_tmpKey != null) {
                if (!_collectionEmployees.containsKey(_tmpKey)) {
                  _collectionEmployees.put(_tmpKey, new ArrayList<EmployeeEntity>());
                }
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipemployeesAscomWesurePayrollDataLocalEntityEmployeeEntity(_collectionEmployees);
            final List<PayrollWithEmployees> _result = new ArrayList<PayrollWithEmployees>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PayrollWithEmployees _item;
              final PayrollEntity _tmpPayroll;
              final String _tmpId;
              if (_cursor.isNull(_cursorIndexOfId)) {
                _tmpId = null;
              } else {
                _tmpId = _cursor.getString(_cursorIndexOfId);
              }
              final long _tmpCreationDate;
              _tmpCreationDate = _cursor.getLong(_cursorIndexOfCreationDate);
              _tmpPayroll = new PayrollEntity(_tmpId,_tmpCreationDate);
              final ArrayList<EmployeeEntity> _tmpEmployeesCollection;
              final String _tmpKey_1;
              if (_cursor.isNull(_cursorIndexOfId)) {
                _tmpKey_1 = null;
              } else {
                _tmpKey_1 = _cursor.getString(_cursorIndexOfId);
              }
              if (_tmpKey_1 != null) {
                _tmpEmployeesCollection = _collectionEmployees.get(_tmpKey_1);
              } else {
                _tmpEmployeesCollection = new ArrayList<EmployeeEntity>();
              }
              _item = new PayrollWithEmployees(_tmpPayroll,_tmpEmployeesCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<PayrollWithEmployees> observePayroll(final String payrollId) {
    final String _sql = "SELECT * FROM payrolls WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (payrollId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, payrollId);
    }
    return CoroutinesRoom.createFlow(__db, true, new String[] {"employees",
        "payrolls"}, new Callable<PayrollWithEmployees>() {
      @Override
      @Nullable
      public PayrollWithEmployees call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfCreationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "creationDate");
            final ArrayMap<String, ArrayList<EmployeeEntity>> _collectionEmployees = new ArrayMap<String, ArrayList<EmployeeEntity>>();
            while (_cursor.moveToNext()) {
              final String _tmpKey;
              if (_cursor.isNull(_cursorIndexOfId)) {
                _tmpKey = null;
              } else {
                _tmpKey = _cursor.getString(_cursorIndexOfId);
              }
              if (_tmpKey != null) {
                if (!_collectionEmployees.containsKey(_tmpKey)) {
                  _collectionEmployees.put(_tmpKey, new ArrayList<EmployeeEntity>());
                }
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipemployeesAscomWesurePayrollDataLocalEntityEmployeeEntity(_collectionEmployees);
            final PayrollWithEmployees _result;
            if (_cursor.moveToFirst()) {
              final PayrollEntity _tmpPayroll;
              final String _tmpId;
              if (_cursor.isNull(_cursorIndexOfId)) {
                _tmpId = null;
              } else {
                _tmpId = _cursor.getString(_cursorIndexOfId);
              }
              final long _tmpCreationDate;
              _tmpCreationDate = _cursor.getLong(_cursorIndexOfCreationDate);
              _tmpPayroll = new PayrollEntity(_tmpId,_tmpCreationDate);
              final ArrayList<EmployeeEntity> _tmpEmployeesCollection;
              final String _tmpKey_1;
              if (_cursor.isNull(_cursorIndexOfId)) {
                _tmpKey_1 = null;
              } else {
                _tmpKey_1 = _cursor.getString(_cursorIndexOfId);
              }
              if (_tmpKey_1 != null) {
                _tmpEmployeesCollection = _collectionEmployees.get(_tmpKey_1);
              } else {
                _tmpEmployeesCollection = new ArrayList<EmployeeEntity>();
              }
              _result = new PayrollWithEmployees(_tmpPayroll,_tmpEmployeesCollection);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private void __fetchRelationshipemployeesAscomWesurePayrollDataLocalEntityEmployeeEntity(
      @NonNull final ArrayMap<String, ArrayList<EmployeeEntity>> _map) {
    final Set<String> __mapKeySet = _map.keySet();
    if (__mapKeySet.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchArrayMap(_map, true, (map) -> {
        __fetchRelationshipemployeesAscomWesurePayrollDataLocalEntityEmployeeEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`payrollId`,`name`,`wages`,`exempt` FROM `employees` WHERE `payrollId` IN (");
    final int _inputSize = __mapKeySet == null ? 1 : __mapKeySet.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    if (__mapKeySet == null) {
      _stmt.bindNull(_argIndex);
    } else {
      for (String _item : __mapKeySet) {
        if (_item == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _item);
        }
        _argIndex++;
      }
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "payrollId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfPayrollId = 1;
      final int _cursorIndexOfName = 2;
      final int _cursorIndexOfWages = 3;
      final int _cursorIndexOfExempt = 4;
      while (_cursor.moveToNext()) {
        final String _tmpKey;
        if (_cursor.isNull(_itemKeyIndex)) {
          _tmpKey = null;
        } else {
          _tmpKey = _cursor.getString(_itemKeyIndex);
        }
        if (_tmpKey != null) {
          final ArrayList<EmployeeEntity> _tmpRelation = _map.get(_tmpKey);
          if (_tmpRelation != null) {
            final EmployeeEntity _item_1;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpPayrollId;
            if (_cursor.isNull(_cursorIndexOfPayrollId)) {
              _tmpPayrollId = null;
            } else {
              _tmpPayrollId = _cursor.getString(_cursorIndexOfPayrollId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final double _tmpWages;
            _tmpWages = _cursor.getDouble(_cursorIndexOfWages);
            final boolean _tmpExempt;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfExempt);
            _tmpExempt = _tmp != 0;
            _item_1 = new EmployeeEntity(_tmpId,_tmpPayrollId,_tmpName,_tmpWages,_tmpExempt);
            _tmpRelation.add(_item_1);
          }
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
