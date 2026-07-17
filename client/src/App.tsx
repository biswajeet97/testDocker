import { useEffect, useState } from 'react'
import './App.css'
import getAllEmployee from './ApiService';

function App() {
   const [employees, setEmployees] = useState([]);

  useEffect(() => {
    const fetchEmployee = async () => {
      const employeeList = await getAllEmployee();
      setEmployees(employeeList);
    };

    fetchEmployee();
  }, []);

  return (
    <>
      <h1>Employees</h1>

      {employees.map((employee:any) => (
        <div key={employee.id}>
          <p>{employee.name} {employee.department}</p>
          
        </div>
      ))}
    </>
  );
}

export default App
