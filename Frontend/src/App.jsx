import Home from './pages/Home'
import React from 'react'
import { Route, Routes } from 'react-router-dom'
import { Toaster } from 'react-hot-toast'






const App = () => {
  return (
    <div>
      <AppLayout>
        <Routes>
          <Route path="/" element={<Home />} />
        </Routes>
      </AppLayout>
      <Toaster position="top-right" reverseOrder={false} />
    </div>
  )
}

export default App

