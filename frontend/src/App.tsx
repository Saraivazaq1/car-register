import { useState } from 'react';
import './App.css'
import { Card } from './components/card/card';
import { useCarData } from './hooks/useCarData';
import { CreateModal } from './components/create-modal/create-modal';

function App() {
	const { data } = useCarData();
	const [isModalOpen, setIsModalOpen] = useState(false);

	const handleOpenModal = () => {
		setIsModalOpen(prev => !prev)
	}

	return (
		<div className='container'>
			<h1>Car Register</h1>
			<div className="card-grid">
				{data?.map(carData =>
					<Card
						key={carData.id}
						price={carData.price}
						title={carData.title}
						image={carData.image}
					/>
				)}
			</div>
			{isModalOpen && <CreateModal closeModal={handleOpenModal}/>}
			<button onClick={handleOpenModal}>novo</button>
		</div>
	)
}

export default App