import { Route, Routes } from 'react-router-dom'
import HomePage from './pages/HomePage'
import ConfigPage from './pages/ConfigPage'
import EventScreen from './pages/EventScreen'
import TransactionsPage from './pages/TransactionsPage'

function App() {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/config" element={<ConfigPage />} />
      <Route path="/venda" element={<EventScreen />} />
      <Route path="/transacoes" element={<TransactionsPage />} />
    </Routes>
  )
}

export default App
