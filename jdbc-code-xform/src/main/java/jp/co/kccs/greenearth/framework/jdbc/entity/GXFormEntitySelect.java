package jp.co.kccs.greenearth.framework.jdbc.entity;

import jp.co.kccs.greenearth.commons.collection.GPair;
import jp.co.kccs.greenearth.framework.jdbc.GDatabase;
import jp.co.kccs.greenearth.framework.jdbc.GExpression;
import jp.co.kccs.greenearth.framework.jdbc.GQueryResult;
import jp.co.kccs.greenearth.framework.jdbc.GRecord;
import jp.co.kccs.greenearth.framework.jdbc.GRecordSet;
import jp.co.kccs.greenearth.framework.jdbc.GSelect;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GColumn;
import jp.co.kccs.greenearth.framework.jdbc.entity.repository.GEntity;
import jp.co.kccs.greenearth.framework.jdbc.sql.GSQLPiece;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GXFormEntitySelect implements GEntitySelect {
	private GEntitySelect entitySelect;
	private String name;

	@Override
	public GEntitySelect distinct() {
		return entitySelect.distinct();
	}

	@Override
	public GEntitySelect fields(String... strings) {
		return entitySelect.fields(strings);
	}

	@Override
	public GEntitySelect fields(GSelectColumn... gSelectColumns) {
		return entitySelect.fields(gSelectColumns);
	}

	@Override
	public GEntitySelect fields(GSelectColumnList gSelectColumnList) {
		return entitySelect.fields(gSelectColumnList);
	}

	@Override
	public GEntitySelect innerJoinFK(String s, Object... objects) {
		return entitySelect.innerJoinFK(s, objects);
	}

	@Override
	public GEntitySelect innerJoinFK(String s, String s1, Object... objects) {
		return entitySelect.innerJoinFK(s, s1, objects);
	}

	@Override
	public GEntitySelect innerJoin(String s, GExpression gExpression) {
		return entitySelect.innerJoin(s, gExpression);
	}

	@Override
	public GEntitySelect innerJoin(String s, String s1, GExpression gExpression) {
		return entitySelect.innerJoin(s, s1, gExpression);
	}

	@Override
	public GEntitySelect leftOuterJoinFK(String s, Object... objects) {
		return entitySelect.leftOuterJoinFK(s, objects);
	}

	@Override
	public GEntitySelect leftOuterJoinFK(String s, String s1, Object... objects) {
		return entitySelect.leftOuterJoinFK(s, s1, objects);
	}

	@Override
	public GEntitySelect leftOuterJoin(String s, GExpression gExpression) {
		return entitySelect.leftOuterJoin(s, gExpression);
	}

	@Override
	public GEntitySelect leftOuterJoin(String s, String s1, GExpression gExpression) {
		return entitySelect.leftOuterJoin(s, s1, gExpression);
	}

	@Override
	public GEntitySelect rightOuterJoinFK(String s, Object... objects) {
		return entitySelect.rightOuterJoinFK(s, objects);
	}

	@Override
	public GEntitySelect rightOuterJoinFK(String s, String s1, Object... objects) {
		return entitySelect.rightOuterJoinFK(s, s1, objects);
	}

	@Override
	public GEntitySelect rightOuterJoin(String s, GExpression gExpression) {
		return entitySelect.rightOuterJoin(s, gExpression);
	}

	@Override
	public GEntitySelect rightOuterJoin(String s, String s1, GExpression gExpression) {
		return entitySelect.rightOuterJoin(s, s1, gExpression);
	}

	@Override
	public GEntitySelect wherePK(Object... objects) {
		return entitySelect.wherePK(objects);
	}

	@Override
	public GEntitySelect whereUK(String s, Object... objects) {
		return entitySelect.whereUK(s, objects);
	}

	@Override
	public GEntitySelect where(GExpression gExpression) {
		return entitySelect.where(gExpression);
	}

	@Override
	public GEntitySelect groupBy(String... strings) {
		return entitySelect.groupBy(strings);
	}

	@Override
	public GEntitySelect groupBy(GSelectColumn... gSelectColumns) {
		return entitySelect.groupBy(gSelectColumns);
	}

	@Override
	public GEntitySelect having(GExpression gExpression) {
		return entitySelect.having(gExpression);
	}

	@Override
	public GEntitySelect orderBy(GSelectColumn... gSelectColumns) {
		return entitySelect.orderBy(gSelectColumns);
	}

	@Override
	public GEntitySelect union(GSelect<?> gSelect) {
		return entitySelect.union(gSelect);
	}

	@Override
	public GEntitySelect unionAll(GSelect<?> gSelect) {
		return entitySelect.unionAll(gSelect);
	}

	@Override
	public GEntitySelect forUpdate() {
		return entitySelect.forUpdate();
	}

	@Override
	public GEntitySelect forUpdateNoWait() {
		return entitySelect.forUpdateNoWait();
	}

	@Override
	public GEntitySelect forUpdate(int i) {
		return entitySelect.forUpdate(i);
	}

	@Override
	public void init(GEntity gEntity, String s) {
		entitySelect.init(gEntity, s);
	}

	@Override
	public GColumn lookupColumn(String s) {
		return entitySelect.lookupColumn(s);
	}

	@Override
	public GEntity getEntity() {
		return entitySelect.getEntity();
	}

	@Override
	public String getEntityAlias() {
		return entitySelect.getEntityAlias();
	}

	@Override
	public void setEntityAlias(String s) {
		entitySelect.setEntityAlias(s);
	}

	@Override
	public GSelectColumnList getSelectColumns() {
		return entitySelect.getSelectColumns();
	}

	@Override
	public List<GJoinData> getJoinList() {
		return entitySelect.getJoinList();
	}

	@Override
	public GExpression getWhereExpression() {
		return entitySelect.getWhereExpression();
	}

	@Override
	public List<GSelectColumn> getGroupColumns() {
		return entitySelect.getGroupColumns();
	}

	@Override
	public GExpression getHavingExpression() {
		return entitySelect.getHavingExpression();
	}

	@Override
	public List<GSelectColumn> getOrderColumns() {
		return entitySelect.getOrderColumns();
	}

	@Override
	public List<GPair<GSelect<?>, Boolean>> getUnionList() {
		return entitySelect.getUnionList();
	}

	@Override
	public int getWaitTime() {
		return entitySelect.getWaitTime();
	}

	@Override
	public boolean isDistinct() {
		return entitySelect.isDistinct();
	}

	@Override
	public boolean isForUpdate() {
		return entitySelect.isForUpdate();
	}

	@Override
	public boolean isNoWait() {
		return entitySelect.isNoWait();
	}

	@Override
	public GSelectColumn createSelectColumn(String s) {
		return entitySelect.createSelectColumn(s);
	}

	@Override
	public GSelectColumn createSelectColumn(String s, GColumn gColumn) {
		return entitySelect.createSelectColumn(s, gColumn);
	}

	@Override
	public GSelectColumn createSelectColumn(GExpression gExpression) {
		return entitySelect.createSelectColumn(gExpression);
	}

	@Override
	public GSelectColumnList createSelectColumnList() {
		return entitySelect.createSelectColumnList();
	}

	@Override
	public GSelectColumnList createSelectColumnList(String s) {
		return entitySelect.createSelectColumnList(s);
	}

	@Override
	public GSelectColumnList createSelectColumnList(GEntity gEntity, String s) {
		return entitySelect.createSelectColumnList(gEntity, s);
	}

	@Override
	public GSelectColumnList createSelectColumnListAll() {
		return entitySelect.createSelectColumnListAll();
	}

	@Override
	public GRecord findRecord() throws SQLException {
		return entitySelect.findRecord();
	}

	@Override
	public GRecord findRecord(Connection connection) throws SQLException {
		return entitySelect.findRecord(connection);
	}

	@Override
	public List<GRecord> findList() throws SQLException {
		return entitySelect.findList();
	}

	@Override
	public List<GRecord> findList(Connection connection) throws SQLException {
		return entitySelect.findList(connection);
	}

	@Override
	public GRecordSet findRecordSet() throws SQLException {
		return entitySelect.findRecordSet();
	}

	@Override
	public GRecordSet findRecordSet(Connection connection) throws SQLException {
		return entitySelect.findRecordSet(connection);
	}

	@Override
	public ResultSet findResultSet() throws SQLException {
		return entitySelect.findResultSet();
	}

	@Override
	public ResultSet findResultSet(Connection connection) throws SQLException {
		return entitySelect.findResultSet(connection);
	}

	@Override
	public GEntitySelect range(int i, int i1) {
		return entitySelect.range(i, i1);
	}

	@Override
	public GSQLPiece createSelectStatement() {
		return entitySelect.createSelectStatement();
	}

	@Override
	public GRecord createRecord(ResultSet resultSet) throws SQLException {
		return entitySelect.createRecord(resultSet);
	}

	@Override
	public List<GRecord> createRecordList(ResultSet resultSet, int i, int i1) throws SQLException {
		return entitySelect.createRecordList(resultSet, i, i1);
	}

	@Override
	public List<GRecord> createRecordList(ResultSet resultSet) throws SQLException {
		return entitySelect.createRecordList(resultSet);
	}

	@Override
	public GRecordSet createRecordSet(ResultSet resultSet) throws SQLException {
		return entitySelect.createRecordSet(resultSet);
	}

	@Override
	public int getStartRowIndex() {
		return entitySelect.getStartRowIndex();
	}

	@Override
	public int getListSize() {
		return entitySelect.getListSize();
	}

	@Override
	public int count() throws SQLException {
		return entitySelect.count();
	}

	@Override
	public int count(Connection connection) throws SQLException {
		return entitySelect.count(connection);
	}

	@Override
	public GEntitySelect managementID(String s) {
		return entitySelect.managementID(s);
	}

	@Override
	public GEntitySelect queryTimeout(int i) {
		return entitySelect.queryTimeout(i);
	}

	@Override
	public GQueryResult nativeCall() throws SQLException {
		return entitySelect.nativeCall();
	}

	@Override
	public GQueryResult nativeCall(Connection connection) throws SQLException {
		return entitySelect.nativeCall(connection);
	}

	@Override
	public SQLException generalizeException(SQLException e) {
		return entitySelect.generalizeException(e);
	}

	@Override
	public void clear() {
		entitySelect.clear();
	}

	@Override
	public String getManagementID() {
		return entitySelect.getManagementID();
	}

	@Override
	public int getQueryTimeout() {
		return entitySelect.getQueryTimeout();
	}

	@Override
	public GDatabase getDatabase() {
		return entitySelect.getDatabase();
	}
}
