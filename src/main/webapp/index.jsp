<html>
<body>
	<h2>index.jsp</h2>

	<div align="center" style="border: 2px solid green;">
		<form action="req1" method="get">
			<table>
				<tr>
					<td align="right">ID:</td>
					<td><input type="text" name="id" value="0" /></td>
				</tr>

				<tr>
					<td align="right">Name:</td>
					<td><input type="text" name="name" /></td>
				</tr>

				<tr>
					<td align="right">City:</td>
					<td><input type="text" name="city" /></td>
				</tr>

				<tr>
					<td align="right">Percentage:</td>
					<td><input type="text" name="percentage" value="0.0" /></td>
				</tr>

				<tr>
					<td colspan="2" align="center"><input type="submit" name="b1"
						value="Add" /> <input type="submit" name="b1" value="Delete" />
						<input type="submit" name="b1" value="Display" /></td>
				</tr>
			</table>
		</form>

		<%
		String msg = (String) request.getAttribute("msg");
		%>
		<font color="red"> <%
 if (msg != null) {
 	out.println(msg);
 }
 %>
		</font>
	</div>


</body>
</html>
