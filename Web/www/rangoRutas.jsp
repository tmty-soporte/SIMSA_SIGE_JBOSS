<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="com.tecmty.util.ComboBean"%>



<%!	String buildOptions(List lista,List lecturistas,int pos){
		int j=0;
		StringBuffer sbRet = new StringBuffer("");
		for(Iterator i = lista.iterator(); i.hasNext();){
			
				
				//sbRet.append("<option value='").append(1).append("'>").append("Ismael Lopez Vazquez").append("</option>").append("/selected");
			
			ComboBean cbTmp = (ComboBean)i.next();
			String a=cbTmp.getValue();
			String b=lecturistas.get(pos).toString();
			if(a.equals(b))//PREGUNTAMOS QUE SI EL LECTURISTA ANTERIOR ES EL MISMO QUE EL DE MI COMBO PARA SELECCIONARLO
			  sbRet.append("<option value='").append(cbTmp.getKey()).append("' selected='selected").append("'>").append(cbTmp.getValue()).append("</option>");
			else
			  sbRet.append("<option value='").append(cbTmp.getKey()).append("'>").append(cbTmp.getValue()).append("</option>");
			j++;
			
		}
		return sbRet.toString();
	}
%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%">
      <tr>
        <td align="center">
          <html:form method="post" action="/ordenaRutas.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="subsistema"/>
            <html:hidden property="sector"/>
            
            <table align="center"><tr><td><html:errors property="errorBD"/></td></tr></table><br>
        
           <!--aqui empiezan los resultados-->
            <table width="500" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td width="2"><img border="0" src="img/tl.gif"></td><td class="mtb"
                                                                                                                                                      width="4378"></td><td width="12"><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"
                                                                                                                                                                                                                                          width="2"></td><td class="mbg"
                                                                                                                                                                                                                                                             width="4378">
     <table cellspacing="4" cellpadding="0" width="100%">
        <tr>
           <td colspan="2">
                  <!--aqui empiezan los botones de edicion-->
             <table width="100%" cellspacing="0" cellpadding="0">
             <tr>
              <td colspan="2">
              <table align="center">
                    <tr>
                <td class="headerTable" align="right">
                  <bean:message key="generarutas.subsistema"/>
                  :
                </td>
                <td align="left" class="input" style="border:none;">
                <%=request.getAttribute("subName")%>
                </td>
                <td class="headerTable" align="right">
                  <bean:message key="generarutas.sector"/>
                  :
                </td>
                <td align="left" class="input" style="border:none;">
                <%=request.getAttribute("secName")%>
                </td>
                  </tr>
              </table>
               </td>
               </tr>
                <tr>
                  <td align="left">
                        <button class="boton" onclick="fBtnAgregarSubRuta(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonanadir1.gif" border="0" alt="Agregar"></button>
                        <button class="boton" onclick="fBtnBorrarSubRuta(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonquitar1.gif" border="0" alt="Borrar"></button>
                          <button class="boton"
                                  onclick="calculaRangos(event, this.form); return false;"
                                  onmouseover="fActivo(this.firstChild);"
                                  onmouseout="fInactivo(this.firstChild);">
                            <img src="img/botoncalcular1.gif" border="0"
                                 alt="Calcula Rangos"/>
                          </button>
                        </td>
                  
        <td align="right">
           <table>
           <tr>
             <td class="headerTable"><bean:message key="generarutas.numeroctas"/>:</td>
             <td align="left">
               <html:text styleClass="input" property="numCuentas" style="border:none;width:100%" readonly="true"/>
             </td>
           </tr>
           </table>
        </td>
               </tr>
             </table>
                  <!--aqui terminan los botones de edicion-->
                </td>
                <td align="right">
                  <!--aqui empiezan los botones de navegacion-->
                  <table cellspacing="0" cellpadding="0">
                    <tr>
                    
                      <td><%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
	if(keyPage != null){
		Pager pager = (Pager)session.getAttribute(keyPage);
		if(pager != null && pager.getNumPages()>0){
                request.setAttribute("tabla",pager.getPage());
                session.setAttribute("currentPage",new Integer(pager.getCurrentPage()));
                }

	}
%>
                      </td>
                    </tr>
                  </table>
                  <!--aqui terminan los botones de navegacion-->
                </td>
              </tr>
              <tr>
                <td colspan="2">
                  <!--aqui empieza el grid de resultados-->
                  <table border="0" cellspacing="1" width="100%">
                  <tr class="headerGrid">
                      <th>
                      
                      </th>
                      <th>
                        <bean:message key="generarutas.subRuta"/>
                      </th>
                      <th>
                        <bean:message key="generarutas.rango"/>
                      </th>
                      <th>
                        <bean:message key="generarutas.lecturista"/>
                      </th>
                      <th>
                        <bean:message key="generarutas.lecturistaAnterior"/>
                      </th>
                      
        
                    </tr>
                    
                    <%	boolean toogle = false; int k=-1;
%>
                    <logic:present name="tabla" scope="request">
                      <logic:iterate name="tabla" id="rutas"
                                     type="com.tecmty.db.bean.RoutesRangeDO">
                        <%	toogle = !toogle; k++;
%>
            
                        <tr align="center" class="tableResults<%=toogle?0:1%>">
                        <td align="center">
                         <html:multibox property="cbId">
                               <bean:write name="rutas" property="pk"/></html:multibox>
                          </td>
                          
                          <td align="center">
                            <bean:write name="rutas"
                                        property="subRouteId"/>
                                        
                          </td>
                           <td align="center">
                          <logic:notEqual value="-1" name="rutas" property="range">
                          <input style="width:80%;height:15px;text-align:center;" onkeypress="if(obtenTecla(event)=='13') return false; else return true;" onkeyup="return sumaRangos(event, this.form);" id="rango_<bean:write name="rutas" property="pk"/>"  name="rango_<bean:write name="rutas" property="pk"/>" class="tableResults<%=toogle?0:1%>" value="<bean:write name="rutas" property="range"/>"/>
                          </logic:notEqual>
                          <logic:equal value="-1" name="rutas" property="range">
                          <input style="width:80%;height:15px;text-align:center;" onkeypress="if(obtenTecla(event)=='13') return false; else return true;" onkeyup="return sumaRangos(event, this.form);" id="rango_<bean:write name="rutas" property="pk"/>"  name="rango_<bean:write name="rutas" property="pk"/>" class="tableResults<%=toogle?0:1%>" value=""/>
                          </logic:equal>
                          </td>          
                          <!-- OK -->
                          <td align="center">
                            <select  class="input" name="lecturista_<bean:write name="rutas" property="pk"/>" style="height:17px;font-size:8pt;font-family:Tahoma;">
                            <%=buildOptions((List)request.getAttribute("comboLecturistas"),(List)request.getAttribute("ordenarutaslecturista"),k)%>
                            </select>            
                         </td>
                         
                          <td align="left" nowrap>
                            <bean:write name="rutas"
                                        property="lecturista"/>
                                        
                          </td>
                        </tr>
                      </logic:iterate>
                       <tr align="center" class="tableResults<%=toogle?0:1%>">
                          <td align="center">
                          </td>
                          <td align="center">
                          </td>
                          <td align="center">
                           <html:text  styleClass="input" property="totalRangos" style="width:80%;height:15px;text-align:center;" readonly="true"/>
                          </td>
                          <td align="center">
                           </td>
                           <td align="center">
                           </td>
                        </tr>
                         <tr align="center" class="tableResults<%=toogle?0:1%>">
                          <td align="center">
                          </td>
                          <td align="center">
                          </td>
                          <td align="center">
                           <html:text  styleClass="input" property="cuentasFaltantes" style="width:80%;height:15px;text-align:center;color:red;border-color:red;font-weight: bold;" readonly="true"/>
                          </td>
                          <td align="center">
                           </td>
                           <td align="center">
                           </td>
                        </tr>
                    </logic:present>
            
                    <logic:notPresent name="tabla" scope="request">
                      <tr align="center" class="tableResults0">
                        <td colspan="5" class="error" align="center"><bean:message key="general.sinDatos"/></td>
                      </tr>
                    </logic:notPresent>
                  </table>     
                  <!--aqui termina el grid de resultados-->
                </td>
              </tr>
                <tr><td align="right" colspan="2">          
                  <table cellspacing="0" cellpadding="0">
                    <tr>
                      <td>
                      <logic:present name="tabla" scope="request">
                         <button name=btnValidate class="boton"
                                  onclick="if(validaRangos(this.form)){fBtnSubmitOrdena(this.form);btnValidate.disabled='true';imgBtn.src='img/botonelegir3.gif'};return false;"
                                  onmouseover="fActivo(this.firstChild);"
                                  onmouseout="fInactivo(this.firstChild);">
                            <img name="imgBtn" src="img/botonelegir1.gif" border="0"
                                 alt="OK"/>
                          </button>
                    </logic:present>
                    <logic:notPresent name="tabla" scope="request">
                       <button class="boton"
                                  onmouseover="fActivo(this.firstChild);"
                                  onmouseout="fInactivo(this.firstChild);">
                            <img src="img/botonelegir3.gif" border="0"
                                 alt="OK"/>
                          </button>
                    </logic:notPresent>
                        </td>
                    </tr>
                  </table></td>
                  </tr>
                 
            </table>
            </td><td class="mrb" width="12"></td></tr><tr><td width="2"><img border="0" src="img/bl.gif"></td><td class="mbb"
                                                                                                                  width="4378"></td><td width="12"><img border="0" src="img/br.gif"></td></tr></table> 
        <!--aqui terminan los resultados-->

        <br><table align="center"><tr><td><html:errors property="errorBD"/></td></tr></table>
        
        <script type="text/javascript">
                function fLoad(){
                  sumaRangos(event, document.forms[0]);
                }function fLoadOthers(){
                  sumaRangos(event, document.forms[0]);
                }
                    </script>
        
          </html:form>
        </td>
      </tr>
    </table>