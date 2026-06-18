import React, { useState } from 'react';
import axios from 'axios';
import toast from 'react-hot-toast';
import { Calendar, FileText, Send, Sparkles, User, AlertCircle, Clock, CheckCircle2, Activity } from 'lucide-react';

const BookingEngine = () => {
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [triageResult, setTriageResult] = useState(null);
  
  const [formData, setFormData] = useState({
    patientName: 'MD Saif Sultan',
    symptoms: '',
    preferredDate: ''
  });

  const handleInputChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setTriageResult(null);

    try {
      // Send to Spring Boot
      const response = await axios.post('http://localhost:8080/api/appointments/triage', formData);
      
      // Save the Java response data to React state
      setTriageResult(response.data);

      toast.success('Consultation scheduled successfully!', {
        position: 'top-right',
        style: { background: '#10b981', color: '#fff', fontWeight: 'bold' }
      });
      
      setFormData({ ...formData, symptoms: '', preferredDate: '' }); 
      
    } catch (error) {
      console.error(error);
      toast.error('Connection Failed. Ensure Docker/Java server is running on port 8080.');
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <div className="grid grid-cols-1 lg:grid-cols-3 gap-8 relative z-10">

      {/* LEFT SIDE: The Smart Form */}
      <div className="lg:col-span-2 space-y-8">
        
        {/* THE FORM CARD */}
        <div className="bg-white/90 backdrop-blur-md rounded-2xl shadow-sm border border-slate-200 overflow-hidden">
          <div className="px-8 py-6 border-b border-slate-100 bg-slate-50/50">
            <h2 className="text-xl font-bold text-slate-800 flex items-center">
              <Calendar className="w-6 h-6 mr-2 text-brand-500" />
              AI-Assisted Scheduling Engine
            </h2>
            <p className="text-sm text-slate-500 mt-1">
              Describe your symptoms. Our Natural Language Processing (NLP) backend will automatically route you to the correct specialist.
            </p>
          </div>

          <form onSubmit={handleSubmit} className="p-8 space-y-6">
            <div>
              <label className="block text-sm font-semibold text-slate-700 mb-2">Patient Profile</label>
              <div className="relative">
                <User className="absolute left-4 top-1/2 transform -translate-y-1/2 text-slate-400 w-5 h-5" />
                <input 
                  type="text" 
                  name="patientName"
                  value={formData.patientName}
                  readOnly
                  className="w-full pl-12 pr-4 py-3 bg-slate-50 border border-slate-200 rounded-xl text-slate-500 cursor-not-allowed font-medium"
                />
              </div>
            </div>

            <div>
              <label className="block text-sm font-semibold text-slate-700 mb-2">Detailed Symptoms</label>
              <div className="relative">
                <FileText className="absolute left-4 top-4 text-slate-400 w-5 h-5" />
                <textarea 
                  name="symptoms"
                  value={formData.symptoms}
                  onChange={handleInputChange}
                  required
                  placeholder="E.g., I have been experiencing severe chest pressure and radiating pain..."
                  rows="4"
                  className="w-full pl-12 pr-4 py-3 bg-white border border-slate-200 focus:border-brand-500 focus:ring-2 focus:ring-brand-200 rounded-xl text-slate-700 transition-all outline-none resize-none"
                ></textarea>
              </div>
            </div>

            <div>
              <label className="block text-sm font-semibold text-slate-700 mb-2">Preferred Appointment Date</label>
              <div className="relative">
                <Clock className="absolute left-4 top-1/2 transform -translate-y-1/2 text-slate-400 w-5 h-5" />
                <input 
                  type="date" 
                  name="preferredDate"
                  value={formData.preferredDate}
                  onChange={handleInputChange}
                  required
                  className="w-full pl-12 pr-4 py-3 bg-white border border-slate-200 focus:border-brand-500 focus:ring-2 focus:ring-brand-200 rounded-xl text-slate-700 transition-all outline-none"
                />
              </div>
            </div>

            <div className="pt-4">
              <button 
                type="submit" 
                disabled={isSubmitting}
                className={`w-full flex items-center justify-center py-3.5 px-4 rounded-xl text-white font-bold text-sm transition-all shadow-lg ${
                  isSubmitting ? 'bg-slate-400 cursor-not-allowed' : 'bg-slate-900 hover:bg-brand-600 hover:shadow-brand-500/30'
                }`}
              >
                {isSubmitting ? (
                  <div className="flex items-center">
                    <div className="w-5 h-5 border-2 border-white border-t-transparent rounded-full animate-spin mr-3"></div>
                    Processing via Spring Boot Engine...
                  </div>
                ) : (
                  <div className="flex items-center">
                    <Send className="w-4 h-4 mr-2" />
                    Submit to AI Routing Engine
                  </div>
                )}
              </button>
            </div>
          </form>
        </div>

        {/* DYNAMIC RESULT CARD - Only shows when Java sends data back! */}
        {triageResult && (
          <div className="bg-emerald-50 border border-emerald-200 rounded-2xl p-6 shadow-sm animate-in fade-in slide-in-from-bottom-4 duration-500">
            <h3 className="text-lg font-bold text-emerald-900 flex items-center mb-4">
              <CheckCircle2 className="w-6 h-6 mr-2 text-emerald-600" />
              Analysis Complete
            </h3>
            
            <div className="grid grid-cols-2 gap-4">
              <div className="bg-white p-4 rounded-xl border border-emerald-100">
                <p className="text-xs font-bold text-slate-400 uppercase tracking-wider mb-1">Assigned Department</p>
                <p className="font-bold text-slate-800 flex items-center">
                  <Activity className="w-4 h-4 mr-2 text-brand-500"/>
                  {triageResult.assignedDepartment}
                </p>
              </div>
              
              <div className="bg-white p-4 rounded-xl border border-emerald-100">
                <p className="text-xs font-bold text-slate-400 uppercase tracking-wider mb-1">Priority Level</p>
                <p className={`font-bold flex items-center ${
                  triageResult.priorityLevel === 'CRITICAL' ? 'text-red-600' : 
                  triageResult.priorityLevel === 'HIGH' ? 'text-amber-600' : 'text-emerald-600'
                }`}>
                  <AlertCircle className="w-4 h-4 mr-2"/>
                  {triageResult.priorityLevel}
                </p>
              </div>

              <div className="bg-white p-4 rounded-xl border border-emerald-100 col-span-2">
                <p className="text-xs font-bold text-slate-400 uppercase tracking-wider mb-1">Assigned Specialist</p>
                <p className="font-bold text-slate-800 flex items-center">
                  <User className="w-4 h-4 mr-2 text-brand-500"/>
                  {triageResult.assignedDoctor}
                </p>
                <p className="text-xs text-slate-500 mt-2 pt-2 border-t border-slate-100">
                  {triageResult.message}
                </p>
              </div>
            </div>
          </div>
        )}
      </div>

      {/* RIGHT SIDE: Information Panel */}
      <div className="space-y-6">
        <div className="bg-gradient-to-br from-slate-900 to-slate-800 rounded-2xl shadow-lg p-6 text-white border border-slate-700 relative overflow-hidden">
          <div className="absolute top-[-20%] right-[-10%] w-32 h-32 bg-brand-500 rounded-full mix-blend-screen filter blur-[50px] opacity-50"></div>
          
          <h3 className="text-lg font-bold mb-4 flex items-center relative z-10">
            <Sparkles className="w-5 h-5 mr-2 text-brand-400" />
            How AI Routing Works
          </h3>
          <ul className="space-y-4 text-sm text-slate-300 relative z-10">
            <li className="flex items-start">
              <div className="w-6 h-6 rounded-full bg-slate-800 flex items-center justify-center text-[10px] font-bold text-brand-400 mr-3 flex-shrink-0 border border-slate-700">1</div>
              <p>Your symptoms are securely transmitted to the Spring Boot Backend.</p>
            </li>
            <li className="flex items-start">
              <div className="w-6 h-6 rounded-full bg-slate-800 flex items-center justify-center text-[10px] font-bold text-brand-400 mr-3 flex-shrink-0 border border-slate-700">2</div>
              <p>The Java NLP Service scans the text for medical keywords.</p>
            </li>
            <li className="flex items-start">
              <div className="w-6 h-6 rounded-full bg-slate-800 flex items-center justify-center text-[10px] font-bold text-brand-400 mr-3 flex-shrink-0 border border-slate-700">3</div>
              <p>The system routes you to the correct specialist and locks the appointment slot.</p>
            </li>
          </ul>
        </div>
      </div>

    </div>
  );
};

export default BookingEngine;