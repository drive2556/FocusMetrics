package com.focusmetrics.data.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.focusmetrics.data.db.entity.SessionEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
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
public final class SessionDao_Impl implements SessionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SessionEntity> __insertionAdapterOfSessionEntity;

  private final EntityDeletionOrUpdateAdapter<SessionEntity> __updateAdapterOfSessionEntity;

  public SessionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSessionEntity = new EntityInsertionAdapter<SessionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sessions` (`id`,`category_id`,`preset_id`,`start_time`,`end_time`,`planned_duration_ms`,`actual_duration_ms`,`is_completed`,`date_day`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SessionEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCategoryId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getCategoryId());
        }
        if (entity.getPresetId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getPresetId());
        }
        statement.bindLong(4, entity.getStartTime());
        if (entity.getEndTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getEndTime());
        }
        statement.bindLong(6, entity.getPlannedDurationMs());
        statement.bindLong(7, entity.getActualDurationMs());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindString(9, entity.getDateDay());
        statement.bindString(10, entity.getNotes());
      }
    };
    this.__updateAdapterOfSessionEntity = new EntityDeletionOrUpdateAdapter<SessionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `sessions` SET `id` = ?,`category_id` = ?,`preset_id` = ?,`start_time` = ?,`end_time` = ?,`planned_duration_ms` = ?,`actual_duration_ms` = ?,`is_completed` = ?,`date_day` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SessionEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCategoryId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getCategoryId());
        }
        if (entity.getPresetId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getPresetId());
        }
        statement.bindLong(4, entity.getStartTime());
        if (entity.getEndTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getEndTime());
        }
        statement.bindLong(6, entity.getPlannedDurationMs());
        statement.bindLong(7, entity.getActualDurationMs());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindString(9, entity.getDateDay());
        statement.bindString(10, entity.getNotes());
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final SessionEntity session, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfSessionEntity.insertAndReturnId(session);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final SessionEntity session, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSessionEntity.handle(session);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final long id, final Continuation<? super SessionEntity> $completion) {
    final String _sql = "SELECT * FROM sessions WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SessionEntity>() {
      @Override
      @Nullable
      public SessionEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "category_id");
          final int _cursorIndexOfPresetId = CursorUtil.getColumnIndexOrThrow(_cursor, "preset_id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "start_time");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_time");
          final int _cursorIndexOfPlannedDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "planned_duration_ms");
          final int _cursorIndexOfActualDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "actual_duration_ms");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final SessionEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpCategoryId;
            if (_cursor.isNull(_cursorIndexOfCategoryId)) {
              _tmpCategoryId = null;
            } else {
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
            }
            final Long _tmpPresetId;
            if (_cursor.isNull(_cursorIndexOfPresetId)) {
              _tmpPresetId = null;
            } else {
              _tmpPresetId = _cursor.getLong(_cursorIndexOfPresetId);
            }
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final long _tmpPlannedDurationMs;
            _tmpPlannedDurationMs = _cursor.getLong(_cursorIndexOfPlannedDurationMs);
            final long _tmpActualDurationMs;
            _tmpActualDurationMs = _cursor.getLong(_cursorIndexOfActualDurationMs);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new SessionEntity(_tmpId,_tmpCategoryId,_tmpPresetId,_tmpStartTime,_tmpEndTime,_tmpPlannedDurationMs,_tmpActualDurationMs,_tmpIsCompleted,_tmpDateDay,_tmpNotes);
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
  public Flow<List<SessionEntity>> getAll() {
    final String _sql = "SELECT * FROM sessions ORDER BY start_time DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sessions"}, new Callable<List<SessionEntity>>() {
      @Override
      @NonNull
      public List<SessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "category_id");
          final int _cursorIndexOfPresetId = CursorUtil.getColumnIndexOrThrow(_cursor, "preset_id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "start_time");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_time");
          final int _cursorIndexOfPlannedDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "planned_duration_ms");
          final int _cursorIndexOfActualDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "actual_duration_ms");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SessionEntity> _result = new ArrayList<SessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpCategoryId;
            if (_cursor.isNull(_cursorIndexOfCategoryId)) {
              _tmpCategoryId = null;
            } else {
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
            }
            final Long _tmpPresetId;
            if (_cursor.isNull(_cursorIndexOfPresetId)) {
              _tmpPresetId = null;
            } else {
              _tmpPresetId = _cursor.getLong(_cursorIndexOfPresetId);
            }
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final long _tmpPlannedDurationMs;
            _tmpPlannedDurationMs = _cursor.getLong(_cursorIndexOfPlannedDurationMs);
            final long _tmpActualDurationMs;
            _tmpActualDurationMs = _cursor.getLong(_cursorIndexOfActualDurationMs);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SessionEntity(_tmpId,_tmpCategoryId,_tmpPresetId,_tmpStartTime,_tmpEndTime,_tmpPlannedDurationMs,_tmpActualDurationMs,_tmpIsCompleted,_tmpDateDay,_tmpNotes);
            _result.add(_item);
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
  public Flow<List<SessionEntity>> getByDateRange(final long fromMs, final long toMs) {
    final String _sql = "SELECT * FROM sessions WHERE start_time >= ? AND start_time < ? ORDER BY start_time DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sessions"}, new Callable<List<SessionEntity>>() {
      @Override
      @NonNull
      public List<SessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "category_id");
          final int _cursorIndexOfPresetId = CursorUtil.getColumnIndexOrThrow(_cursor, "preset_id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "start_time");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_time");
          final int _cursorIndexOfPlannedDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "planned_duration_ms");
          final int _cursorIndexOfActualDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "actual_duration_ms");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SessionEntity> _result = new ArrayList<SessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpCategoryId;
            if (_cursor.isNull(_cursorIndexOfCategoryId)) {
              _tmpCategoryId = null;
            } else {
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
            }
            final Long _tmpPresetId;
            if (_cursor.isNull(_cursorIndexOfPresetId)) {
              _tmpPresetId = null;
            } else {
              _tmpPresetId = _cursor.getLong(_cursorIndexOfPresetId);
            }
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final long _tmpPlannedDurationMs;
            _tmpPlannedDurationMs = _cursor.getLong(_cursorIndexOfPlannedDurationMs);
            final long _tmpActualDurationMs;
            _tmpActualDurationMs = _cursor.getLong(_cursorIndexOfActualDurationMs);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SessionEntity(_tmpId,_tmpCategoryId,_tmpPresetId,_tmpStartTime,_tmpEndTime,_tmpPlannedDurationMs,_tmpActualDurationMs,_tmpIsCompleted,_tmpDateDay,_tmpNotes);
            _result.add(_item);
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
  public Object getByDateRangeOnce(final long fromMs, final long toMs,
      final Continuation<? super List<SessionEntity>> $completion) {
    final String _sql = "SELECT * FROM sessions WHERE start_time >= ? AND start_time < ? ORDER BY start_time DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionEntity>>() {
      @Override
      @NonNull
      public List<SessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "category_id");
          final int _cursorIndexOfPresetId = CursorUtil.getColumnIndexOrThrow(_cursor, "preset_id");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "start_time");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "end_time");
          final int _cursorIndexOfPlannedDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "planned_duration_ms");
          final int _cursorIndexOfActualDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "actual_duration_ms");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final int _cursorIndexOfDateDay = CursorUtil.getColumnIndexOrThrow(_cursor, "date_day");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<SessionEntity> _result = new ArrayList<SessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpCategoryId;
            if (_cursor.isNull(_cursorIndexOfCategoryId)) {
              _tmpCategoryId = null;
            } else {
              _tmpCategoryId = _cursor.getLong(_cursorIndexOfCategoryId);
            }
            final Long _tmpPresetId;
            if (_cursor.isNull(_cursorIndexOfPresetId)) {
              _tmpPresetId = null;
            } else {
              _tmpPresetId = _cursor.getLong(_cursorIndexOfPresetId);
            }
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final long _tmpPlannedDurationMs;
            _tmpPlannedDurationMs = _cursor.getLong(_cursorIndexOfPlannedDurationMs);
            final long _tmpActualDurationMs;
            _tmpActualDurationMs = _cursor.getLong(_cursorIndexOfActualDurationMs);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new SessionEntity(_tmpId,_tmpCategoryId,_tmpPresetId,_tmpStartTime,_tmpEndTime,_tmpPlannedDurationMs,_tmpActualDurationMs,_tmpIsCompleted,_tmpDateDay,_tmpNotes);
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

  @Override
  public Object getGroupedByHour(final long fromMs, final long toMs,
      final Continuation<? super List<SessionDao.HourlyStats>> $completion) {
    final String _sql = "\n"
            + "        SELECT strftime('%H', datetime(start_time / 1000, 'unixepoch', 'localtime')) AS hour,\n"
            + "               SUM(actual_duration_ms) / 60000 AS totalMinutes,\n"
            + "               COUNT(*) AS sessionCount\n"
            + "        FROM sessions\n"
            + "        WHERE start_time >= ? AND start_time < ?\n"
            + "        GROUP BY hour\n"
            + "        ORDER BY hour\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionDao.HourlyStats>>() {
      @Override
      @NonNull
      public List<SessionDao.HourlyStats> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfHour = 0;
          final int _cursorIndexOfTotalMinutes = 1;
          final int _cursorIndexOfSessionCount = 2;
          final List<SessionDao.HourlyStats> _result = new ArrayList<SessionDao.HourlyStats>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionDao.HourlyStats _item;
            final String _tmpHour;
            _tmpHour = _cursor.getString(_cursorIndexOfHour);
            final long _tmpTotalMinutes;
            _tmpTotalMinutes = _cursor.getLong(_cursorIndexOfTotalMinutes);
            final int _tmpSessionCount;
            _tmpSessionCount = _cursor.getInt(_cursorIndexOfSessionCount);
            _item = new SessionDao.HourlyStats(_tmpHour,_tmpTotalMinutes,_tmpSessionCount);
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

  @Override
  public Object getGroupedByDayOfWeek(final long fromMs, final long toMs,
      final Continuation<? super List<SessionDao.DayOfWeekStats>> $completion) {
    final String _sql = "\n"
            + "        SELECT strftime('%w', datetime(start_time / 1000, 'unixepoch', 'localtime')) AS dayOfWeek,\n"
            + "               SUM(actual_duration_ms) / 60000 AS totalMinutes,\n"
            + "               COUNT(*) AS sessionCount\n"
            + "        FROM sessions\n"
            + "        WHERE start_time >= ? AND start_time < ?\n"
            + "        GROUP BY dayOfWeek\n"
            + "        ORDER BY dayOfWeek\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionDao.DayOfWeekStats>>() {
      @Override
      @NonNull
      public List<SessionDao.DayOfWeekStats> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDayOfWeek = 0;
          final int _cursorIndexOfTotalMinutes = 1;
          final int _cursorIndexOfSessionCount = 2;
          final List<SessionDao.DayOfWeekStats> _result = new ArrayList<SessionDao.DayOfWeekStats>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionDao.DayOfWeekStats _item;
            final String _tmpDayOfWeek;
            _tmpDayOfWeek = _cursor.getString(_cursorIndexOfDayOfWeek);
            final long _tmpTotalMinutes;
            _tmpTotalMinutes = _cursor.getLong(_cursorIndexOfTotalMinutes);
            final int _tmpSessionCount;
            _tmpSessionCount = _cursor.getInt(_cursorIndexOfSessionCount);
            _item = new SessionDao.DayOfWeekStats(_tmpDayOfWeek,_tmpTotalMinutes,_tmpSessionCount);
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

  @Override
  public Object getGroupedByCategory(final long fromMs, final long toMs,
      final Continuation<? super List<SessionDao.CategoryStats>> $completion) {
    final String _sql = "\n"
            + "        SELECT c.name AS categoryName, c.color_hex AS colorHex,\n"
            + "               SUM(s.actual_duration_ms) / 60000 AS totalMinutes,\n"
            + "               COUNT(*) AS sessionCount\n"
            + "        FROM sessions s\n"
            + "        LEFT JOIN categories c ON s.category_id = c.id\n"
            + "        WHERE s.start_time >= ? AND s.start_time < ?\n"
            + "        GROUP BY s.category_id\n"
            + "        ORDER BY totalMinutes DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionDao.CategoryStats>>() {
      @Override
      @NonNull
      public List<SessionDao.CategoryStats> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCategoryName = 0;
          final int _cursorIndexOfColorHex = 1;
          final int _cursorIndexOfTotalMinutes = 2;
          final int _cursorIndexOfSessionCount = 3;
          final List<SessionDao.CategoryStats> _result = new ArrayList<SessionDao.CategoryStats>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionDao.CategoryStats _item;
            final String _tmpCategoryName;
            if (_cursor.isNull(_cursorIndexOfCategoryName)) {
              _tmpCategoryName = null;
            } else {
              _tmpCategoryName = _cursor.getString(_cursorIndexOfCategoryName);
            }
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final long _tmpTotalMinutes;
            _tmpTotalMinutes = _cursor.getLong(_cursorIndexOfTotalMinutes);
            final int _tmpSessionCount;
            _tmpSessionCount = _cursor.getInt(_cursorIndexOfSessionCount);
            _item = new SessionDao.CategoryStats(_tmpCategoryName,_tmpColorHex,_tmpTotalMinutes,_tmpSessionCount);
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

  @Override
  public Object getCompletionStats(final long fromMs, final long toMs,
      final Continuation<? super SessionDao.CompletionStats> $completion) {
    final String _sql = "\n"
            + "        SELECT COUNT(*) AS totalSessions,\n"
            + "               SUM(CASE WHEN is_completed = 1 THEN 1 ELSE 0 END) AS completedSessions,\n"
            + "               AVG(actual_duration_ms) / 60000.0 AS avgMinutes,\n"
            + "               SUM(actual_duration_ms) / 60000 AS totalMinutes\n"
            + "        FROM sessions\n"
            + "        WHERE start_time >= ? AND start_time < ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SessionDao.CompletionStats>() {
      @Override
      @Nullable
      public SessionDao.CompletionStats call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfTotalSessions = 0;
          final int _cursorIndexOfCompletedSessions = 1;
          final int _cursorIndexOfAvgMinutes = 2;
          final int _cursorIndexOfTotalMinutes = 3;
          final SessionDao.CompletionStats _result;
          if (_cursor.moveToFirst()) {
            final int _tmpTotalSessions;
            _tmpTotalSessions = _cursor.getInt(_cursorIndexOfTotalSessions);
            final int _tmpCompletedSessions;
            _tmpCompletedSessions = _cursor.getInt(_cursorIndexOfCompletedSessions);
            final double _tmpAvgMinutes;
            _tmpAvgMinutes = _cursor.getDouble(_cursorIndexOfAvgMinutes);
            final long _tmpTotalMinutes;
            _tmpTotalMinutes = _cursor.getLong(_cursorIndexOfTotalMinutes);
            _result = new SessionDao.CompletionStats(_tmpTotalSessions,_tmpCompletedSessions,_tmpAvgMinutes,_tmpTotalMinutes);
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
  public Object getDailyMinutes(final String fromDay, final String toDay,
      final Continuation<? super List<SessionDao.DailyMinutes>> $completion) {
    final String _sql = "\n"
            + "        SELECT date_day, SUM(actual_duration_ms) / 60000 AS totalMinutes\n"
            + "        FROM sessions\n"
            + "        WHERE date_day >= ? AND date_day <= ?\n"
            + "        GROUP BY date_day\n"
            + "        ORDER BY date_day\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, fromDay);
    _argIndex = 2;
    _statement.bindString(_argIndex, toDay);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionDao.DailyMinutes>>() {
      @Override
      @NonNull
      public List<SessionDao.DailyMinutes> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateDay = 0;
          final int _cursorIndexOfTotalMinutes = 1;
          final List<SessionDao.DailyMinutes> _result = new ArrayList<SessionDao.DailyMinutes>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionDao.DailyMinutes _item;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final long _tmpTotalMinutes;
            _tmpTotalMinutes = _cursor.getLong(_cursorIndexOfTotalMinutes);
            _item = new SessionDao.DailyMinutes(_tmpDateDay,_tmpTotalMinutes);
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

  @Override
  public Object getDailySessionCounts(final String fromDay,
      final Continuation<? super List<SessionDao.DailySessionCount>> $completion) {
    final String _sql = "\n"
            + "        SELECT date_day, COUNT(*) AS sessionCount\n"
            + "        FROM sessions\n"
            + "        WHERE date_day >= ?\n"
            + "        GROUP BY date_day\n"
            + "        ORDER BY date_day DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, fromDay);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionDao.DailySessionCount>>() {
      @Override
      @NonNull
      public List<SessionDao.DailySessionCount> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateDay = 0;
          final int _cursorIndexOfSessionCount = 1;
          final List<SessionDao.DailySessionCount> _result = new ArrayList<SessionDao.DailySessionCount>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionDao.DailySessionCount _item;
            final String _tmpDateDay;
            _tmpDateDay = _cursor.getString(_cursorIndexOfDateDay);
            final int _tmpSessionCount;
            _tmpSessionCount = _cursor.getInt(_cursorIndexOfSessionCount);
            _item = new SessionDao.DailySessionCount(_tmpDateDay,_tmpSessionCount);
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

  @Override
  public Object getDropOffByDuration(final long fromMs, final long toMs,
      final Continuation<? super List<SessionDao.DropOffStats>> $completion) {
    final String _sql = "\n"
            + "        SELECT AVG(CAST(actual_duration_ms AS REAL) / planned_duration_ms) AS dropOffRate,\n"
            + "               planned_duration_ms / 60000 AS plannedMinutes\n"
            + "        FROM sessions\n"
            + "        WHERE start_time >= ? AND start_time < ?\n"
            + "          AND is_completed = 0\n"
            + "        GROUP BY planned_duration_ms / 60000\n"
            + "        ORDER BY plannedMinutes\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, fromMs);
    _argIndex = 2;
    _statement.bindLong(_argIndex, toMs);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SessionDao.DropOffStats>>() {
      @Override
      @NonNull
      public List<SessionDao.DropOffStats> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDropOffRate = 0;
          final int _cursorIndexOfPlannedMinutes = 1;
          final List<SessionDao.DropOffStats> _result = new ArrayList<SessionDao.DropOffStats>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SessionDao.DropOffStats _item;
            final double _tmpDropOffRate;
            _tmpDropOffRate = _cursor.getDouble(_cursorIndexOfDropOffRate);
            final int _tmpPlannedMinutes;
            _tmpPlannedMinutes = _cursor.getInt(_cursorIndexOfPlannedMinutes);
            _item = new SessionDao.DropOffStats(_tmpDropOffRate,_tmpPlannedMinutes);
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
