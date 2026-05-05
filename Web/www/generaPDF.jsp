<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/generaPDF.do">

<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

            
                    <!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="lectures.generaPDF"/></strong></h2>
    </div>
       <div class="col-sm-12 col-centered">
  		<div class="box box-default">
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" 
						title="Minimizar"><i class="fa fa-minus"></i>
					</button>
					<div>
					</div>
				</div>
			</div>
	<div class="box-body" onkeypress="return submitUser(event, document.forms[0]);" >
				<div class="form-group col-sm-4">
					<span><bean:message key="lectures.subsistema"/></span>
				<html:select styleClass="input" property="subsistema" style="width:100%">
                  <html:options collection="subsistemaGF" property="subId"
                  labelProperty="subName"/></html:select>   
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="lectures.sector"/></span>
					 <html:select styleClass="input" property="sector" style="width:100%">
					 <html:options collection="sectoresGF" property="secId"
                  labelProperty="secName"/></html:select>  
				</div>
				<div class="form-group col-sm-12" align="right">
					<button data-toggle="tooltip" title="Genera PDF" name="botonGenera" class="boton" onclick="botonGenera.disabled='true';fBtnSubmit(this.form,'doForward.generaPDF');">
					<i class="fa fa-file-pdf-o"></i></button>
                  
				</div>
			</div>
		</div>
	</div>
 
       <br> 
       
      <logic:present name="fueraPeriodo"> 
                   <script type="text/javascript">
                    alert('<bean:write name="fueraPeriodo"/>');
                    </script>
                  </logic:present>
              <logic:present name="finalizado">
                  <script type="text/javascript">
             alert('<bean:write name="finalizado"/>');
             </script>
             </logic:present>
             <logic:present name="rfcVacio">
                  <script type="text/javascript">
                  var aut = confirm('<bean:write name="rfcVacio"/>');
                    if(aut){
			document.forms[0].axn.value = 'generaFact2';
			document.forms[0].submit();		
		}
             </script>
             </logic:present>
            <%-- <logic:present name="alerta"> 
                   <script type="text/javascript">
                    var aut = confirm('<bean:write name="alerta"/>');		
		if(aut){
			document.forms[0].axn.value = 'generaFact';
			document.forms[0].submit();		
		}
                    </script>
                  </logic:present>--%>
          </html:form>
        </td>
      </tr>
    </table>