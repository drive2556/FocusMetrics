package com.focusmetrics.data.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.focusmetrics.data.db.entity.GoalEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class GoalDao_Impl implements GoalDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<GoalEntity> __insertionAdapterOfGoalEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAchievedMinutes;

  public GoalDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfGoalEntity = new EntityInsertionAdapter<GoalEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `goals` (`date_day`,`target_minutes`,`achieved_minutes`) VALUES (?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final GoalEntity entity) {
        statement.bindString(1, entity.getDateDay());
        statement.bindLong(2, entity.getTargetMinutes());
        statement.bindLong(3, entity.getAchievedMinutes());
      }
    };
    this.__preparedStmtOfUpdateAchievedMinutes = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE goals SET achieved_minutes = ? WHERE date_day = ?";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final GoalEntity goal, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfGoalEntity.insert(goal);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAchievedMinutes(final String dateDay, final int minutes,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAchievedMinutes.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, minutes);
        _argIndex = 2;
        _stmt.bindString(_argIndex, dateDay);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateAchievedMinutes.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<GoalEntity> getForDate(final String dateDay) {
    final String _sql = "SELECT * FROM goals WHERE date_day = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dateDay);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"goals"}, new Callable<GoalEntity>() {
      @Override
      @Nullable
      public GoalEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfTargetMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "target_minutes");
          final int _cursorIndexOfAchievedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "achieved_minutes");
          final GoalEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final int _tmpTargetMinutes;
            _tmpTargetMinutes = _cursor.getInt(_cursorIndexOfTargetMinutes);
            final int _tmpAchievedMinutes;
            _tmpAchievedMinutes = _cursor.getInt(_cursorIndexOfAchievedMinutes);
            _result = new GoalEntity(_tmpDateDay,_tmpTargetMinutes,_tmpAchievedMinutes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getForDateOnce(final String dateDay,
      final Continuation<? super GoalEntity> $completion) {
    final String _sql = "SELECT * FROM goals WHERE date_day = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dateDay);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<GoalEntity>() {
      @Override
      @Nullable
      public GoalEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfTargetMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "target_minutes");
          final int _cursorIndexOfAchievedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "achieved_minutes");
          final GoalEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final int _tmpTargetMinutes;
            _tmpTargetMinutes = _cursor.getInt(_cursorIndexOfTargetMinutes);
            final int _tmpAchievedMinutes;
            _tmpAchievedMinutes = _cursor.getInt(_cursorIndexOfAchievedMinutes);
            _result = new GoalEntity(_tmpDateDay,_tmpTargetMinutes,_tmpAchievedMinutes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getFromDate(final String fromDay,
      final Continuation<? super List<GoalEntity>> $completion) {
    final String _sql = "SELECT * FROM goals WHERE date_day >= ? ORDER BY date_day DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, fromDay);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<GoalEntity>>() {
      @Override
      @NonNull
      public List<GoalEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfTargetMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "target_minutes");
          final int _cursorIndexOfAchievedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "achieved_minutes");
          final List<GoalEntity> _result = new ArrayList<GoalEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GoalEntity _item;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final int _tmpTargetMinutes;
            _tmpTargetMinutes = _cursor.getInt(_cursorIndexOfTargetMinutes);
            final int _tmpAchievedMinutes;
            _tmpAchievedMinutes = _cursor.getInt(_cursorIndexOfAchievedMinutes);
            _item = new GoalEntity(_tmpDateDay,_tmpTargetMinutes,_tmpAchievedMinutes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
